import java.awt.*;
import java.awt.event.*;
import java.sql.*;

class VehicleRental extends Frame implements ActionListener {

    Label l1, l2, l3, l4;
    TextField t1, t2, t3;
    Button b1;
    Choice vehicleChoice;

    VehicleRental() {

        setLayout(null);

        l1 = new Label("Customer Name:");
        l1.setBounds(50, 80, 120, 30);
        add(l1);

        t1 = new TextField();
        t1.setBounds(180, 80, 150, 30);
        add(t1);

        l2 = new Label("Select Vehicle:");
        l2.setBounds(50, 130, 120, 30);
        add(l2);

        vehicleChoice = new Choice();
        loadVehicles();
        vehicleChoice.setBounds(180, 130, 150, 30);
        add(vehicleChoice);

        l3 = new Label("No of Days:");
        l3.setBounds(50, 180, 120, 30);
        add(l3);

        t2 = new TextField();
        t2.setBounds(180, 180, 150, 30);
        add(t2);

        b1 = new Button("Rent Vehicle");
        b1.setBounds(120, 240, 120, 30);
        add(b1);

        l4 = new Label("Total Amount:");
        l4.setBounds(50, 290, 250, 30);
        add(l4);

        b1.addActionListener(this);

        setSize(400, 400);
        setVisible(true);
    }

    void loadVehicles() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM vehicles");

            while (rs.next()) {
                vehicleChoice.add(rs.getInt("id") + " - " + rs.getString("name") + " - ₹" + rs.getInt("rent"));
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void actionPerformed(ActionEvent e) {

        try {
            String customerName = t1.getText();
            int days = Integer.parseInt(t2.getText());

            String selected = vehicleChoice.getSelectedItem();
            int vehicleId = Integer.parseInt(selected.split(" - ")[0]);
            int rent = Integer.parseInt(selected.split("₹")[1]);

            int total = rent * days;

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO customers(name, vehicle_id, days, total) VALUES(?,?,?,?)"
            );
            ps.setString(1, customerName);
            ps.setInt(2, vehicleId);
            ps.setInt(3, days);
            ps.setInt(4, total);
            ps.executeUpdate();

            PreparedStatement ps2 = con.prepareStatement(
                "UPDATE vehicles SET status='Rented' WHERE id=?"
            );
            ps2.setInt(1, vehicleId);
            ps2.executeUpdate();

            l4.setText("Total Amount: ₹" + total);

        } catch (Exception ex) {
            System.out.println(ex);
        }
    }

    public static void main(String args[]) {
        new VehicleRental();
    }
}