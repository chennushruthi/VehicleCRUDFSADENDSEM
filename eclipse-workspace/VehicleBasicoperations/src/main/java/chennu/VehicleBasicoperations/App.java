package chennu.VehicleBasicoperations;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main(String[] args)
    {
        try
        {
            // Load Hibernate Configuration
            SessionFactory factory =
                    new Configuration().configure().buildSessionFactory();

            // Open Session
            Session session = factory.openSession();

            // Begin Transaction
            Transaction tx = session.beginTransaction();

            // CREATE (Use fresh IDs)
            Vehicle v1 = new Vehicle(301, "Creta", "Hyundai");
            Vehicle v2 = new Vehicle(302, "Kara", "TATA");
            Vehicle v3 = new Vehicle(303, "Swift", "BMW");
            Vehicle v4 = new Vehicle(304, "i20", "Ford");

            session.save(v1);
            session.save(v2);
            session.save(v3);
            session.save(v4);

            System.out.println("Records Inserted");

            // READ
            Vehicle v = session.get(Vehicle.class, 302);

            if(v != null)
            {
                System.out.println("Vehicle ID   : " + v.getVehicle_id());
                System.out.println("Vehicle Name : " + v.getVehicle_name());
                System.out.println("Vehicle Make : " + v.getVehicle_make());

                // UPDATE
                v.setVehicle_make("Updated TATA");
                session.update(v);
                System.out.println("Record Updated");

                // DELETE
                session.delete(v);
                System.out.println("Record Deleted");
            }

            // Commit Transaction
            tx.commit();

            // Close Session
            session.close();
            factory.close();

            System.out.println("CRUD Operations Completed Successfully");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}