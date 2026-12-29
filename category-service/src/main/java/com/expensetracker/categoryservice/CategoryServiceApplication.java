package com.expensetracker.categoryservice;
import com.expensetracker.categoryservice.category.Category;
import com.expensetracker.categoryservice.category.CategoryRepository;
import org.springframework.boot.*;import org.springframework.boot.autoconfigure.SpringBootApplication;import org.springframework.context.annotation.Bean;import java.util.List;
@SpringBootApplication public class CategoryServiceApplication {
 public static void main(String[] args){SpringApplication.run(CategoryServiceApplication.class,args);}
 @Bean CommandLineRunner seed(CategoryRepository repo){return args->{if(repo.count()==0)repo.saveAll(List.of(new Category("Food","#e59c65"),new Category("Transport","#7d9bc7"),new Category("Bills","#a77bb7"),new Category("Shopping","#d77988"),new Category("Health","#79a99a"),new Category("Salary","#718c67"),new Category("Other","#99998f")));};}
}
