package uz.syncoder.lab.day01;

import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== Bare BeanFactory ===");
        var bf = new DefaultListableBeanFactory();
        bf.registerBeanDefinition("parrot",
                BeanDefinitionBuilder.genericBeanDefinition(Parrot.class).getBeanDefinition());
        System.out.println("registered, calling getBean...");
        bf.getBean(Parrot.class);

        System.out.println("=== ApplicationContext ===");
        var ctx = new AnnotationConfigApplicationContext(AppConfig.class);
        System.out.println("context created, calling getBean...");
        ctx.getBean(Parrot.class);

        BeanDefinition bd = ctx.getBeanDefinition("parrot");
        System.out.println("scope=" + bd.getScope() + ", lazy=" + bd.isLazyInit()
                + ", factoryMethod=" + bd.getFactoryMethodName());
        System.out.println(Arrays.toString(ctx.getBeanDefinitionNames()));
        ctx.close();
    }
}
