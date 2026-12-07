package com.elkabani.mydb;

import com.elkabani.mydb.entities.Address;
import com.elkabani.mydb.entities.User;
import com.elkabani.mydb.repositories.UserRepository;
import com.elkabani.mydb.services.UserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import com.elkabani.mydb.entities.Category;
import com.elkabani.mydb.entities.Product;
import com.elkabani.mydb.repositories.CategoryRepository;
import com.elkabani.mydb.repositories.ProductRepository;
import java.math.BigDecimal;

@SpringBootApplication
public class MyDbApplication {

    public static void main(String[] args) {

      ApplicationContext context = SpringApplication.run(MyDbApplication.class, args);
    //  var repository = context.getBean(UserRepository.class);
        var service = context.getBean(UserService.class);

    //    service.showEntityState();
        //service.showRelatedEntities();
        // Repositories for the lab
            CategoryRepository categories = context.getBean(CategoryRepository.class);
            ProductRepository products = context.getBean(ProductRepository.class);
        //
        //        //new product with a new category
        //        Category kitchen = Category.builder()
        //                .name("Kitchen")
        //                .build();
        //        categories.save(kitchen);
        //
        //        Product blender = Product.builder()
        //                .name("Blender")
        //                .price(new BigDecimal("59.95"))
        //                .category(kitchen)
        //                .build();
        //        products.save(blender);
        //B Add product to category
//        Category savedKitchen = categories.findById(1).orElseThrow();
//
//        Product toaster = Product.builder()
//                .name("Toaster")
//                .price(new BigDecimal("34.50"))
//                .category(savedKitchen)
//                .build();
//        products.save(toaster);

        //C
        //products.deleteById(1L);
  /*    var user = User.builder()
                .name("John")
                .email("john@example.com")
                .password("Password")
                .build();

      /*  var address = Address.builder()
                .city("Cincinnati")
                .state("Ohio")
                .street("123 Main St")
                .zipCode("45202")
                .build();
        user.addAddress(address); */

//        repository.save(user);

//        var user1 = repository.findById(2L).orElseThrow();
//        System.out.println(user1.getEmail());

//        var users = repository.findAll();
//        users.forEach(u->System.out.println(u.getEmail()));

 //       repository.deleteById(1L);
    }

}
