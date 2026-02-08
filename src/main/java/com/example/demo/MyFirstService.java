package com.example.demo;

//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.core.env.Environment;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;
import org.springframework.stereotype.Service;

//@PropertySource("classpath:custom.properties") //for single custom file
// used to give custom(user created) file classpath to read

@Service
//if multiple
@PropertySources({
        @PropertySource("classpath:custom.properties"),
        @PropertySource("classpath:custom.properties.2")
})
public class MyFirstService {

    private final MyFirstClass myFirstClass;
    //private Environment environment;

    @Value("${my.prop}")
    private String customPropertyFromAnotherFile;

    @Value("${my.prop.2}")
    private String customPropertyFromAnotherFile2;

    @Value("${my.custom.property}")     //application.properties
    private String customProperty;

    public MyFirstService(
            @Qualifier("bean1") MyFirstClass myFirstClass) {
        this.myFirstClass = myFirstClass;
    }

    public String tellAStory(){
        return " The dependency is saying :" + myFirstClass.sayHello();
    }

    public String getCustomPropertyFromAnotherFile() {
        return customPropertyFromAnotherFile;
    }

    public String getCustomPropertyFromAnotherFile2() {
        return customPropertyFromAnotherFile2;
    }

    public String getCustomProperty() {
        return customProperty;
    }


    //ENVIRONMENT BEAN
//    public String getJavaVersion(){
//        return environment.getProperty("java.version");
//    }
//
//    public String getOSName(){
//        return environment.getProperty("os.name");
//    }
//
//    public String readProp(){
//        return environment.getProperty("my.custom.property");
//    }
//
//    @Autowired
//    public void setEnvironment(Environment environment) {
//        this.environment = environment;
//    }
}
