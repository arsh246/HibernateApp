import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class App {

    public static void main(String[] args) {

        Configuration configuration = new Configuration().configure();
        configuration.configure("hibernate.cfg.xml");
        configuration.addAnnotatedClass(Song.class);

        try(SessionFactory sessionFactory = configuration.buildSessionFactory()){

            Session session = sessionFactory.openSession();

            Song song = new Song();
            song.setId(1);
            song.setSongName("Emotionless");
            song.setArtist("Drake");

            session.beginTransaction();
            session.persist(song);
            session.getTransaction().commit();


        }
    }
}
