// package portfolio.com.example.spring.EXTRA;

// import java.util.List;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Repository;

// import jakarta.persistence.EntityManager;
// import jakarta.persistence.TypedQuery;
// import portfolio.com.example.spring.User;

// @Repository
// public class UserDaoJpaImpl implements Userdao {

//     private  final EntityManager entityManager;

//     @Autowired
//     public UserDaoJpaImpl(EntityManager entityManager) {
//         this.entityManager = entityManager;
//     }
//     @Override
//     public List<User> findAll() {
//         // Implementation for finding all users
//         TypedQuery<User> query = entityManager.createQuery("from User", User.class);
//         List<User> users = query.getResultList();
        
//         return users; // Replace with actual implementation


//     }

// }
