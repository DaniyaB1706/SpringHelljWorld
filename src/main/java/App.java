import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        HelloWorld helloWorld1 = (HelloWorld) context.getBean("helloworld");
        HelloWorld helloWorld2 = (HelloWorld) context.getBean("helloworld");

        Cat cat1 = (Cat) context.getBean("cat");
        Cat cat2 = (Cat) context.getBean("cat");

        System.out.println("helloWorld1 == helloWorld2: " + (helloWorld1 == helloWorld2));
        System.out.println("cat1 == cat2: " + (cat1 == cat2));

        cat1.setName("Murka");
        System.out.println("cat1 name: " + cat1.getName());
        System.out.println("cat2 name: " + cat2.getName());
    }
}