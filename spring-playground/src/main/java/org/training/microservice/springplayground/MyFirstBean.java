package org.training.microservice.springplayground;

import org.springframework.stereotype.Component;

@Component
public class MyFirstBean {

    private final MyJavaObject myJavaObject;
    public MyFirstBean(MyJavaObject myJavaObjectLoc) {
        this.myJavaObject = myJavaObjectLoc;
    }
}
