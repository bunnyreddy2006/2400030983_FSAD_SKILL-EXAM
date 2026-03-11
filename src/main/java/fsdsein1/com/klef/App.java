package fsdsein1.com.klef;





import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;

public class App {

    public static void main(String[] args) {
        Configuration cfg = new Configuration().configure();
        cfg.configure("NewFile.xml");

        StandardServiceRegistry registry = new StandardServiceRegistryBuilder()
                .applySettings(cfg.getProperties()).build();

        SessionFactory sf = null;
        try {
            sf = cfg.buildSessionFactory(registry);

            Session s = sf.openSession();
     Transaction t = s.beginTransaction();

            // Insert Record
            supplier i = new supplier();
            i.setName("Laptop");
            i.setDescription("Dell Laptop");
            i.setDate("10-03-2026");
            i.setStatus("Available");

            s.save(i);

            // Delete Record by id = 1 (if exists)
           supplier obj = s.get(supplier.class, 1);
            if (obj != null) {
                s.delete(obj);
            }

            t.commit();
            s.close();

            System.out.println("Success");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (sf != null) sf.close();
        }
    }
}