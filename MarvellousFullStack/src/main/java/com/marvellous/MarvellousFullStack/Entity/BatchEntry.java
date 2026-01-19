package com.marvellous.MarvellousFullStack.Entity;

import lombok.Getter;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "BatchDetails")   //database chya collection che nav aahe mongodb chya
@Getter    //project lombok lib aaste tyt te provides us the getter setter method that is the provide the boiler plate code
@Setter
public class BatchEntry
{

    private ObjectId id;  //as java treate every class as a data type  ....so every data type is  internally treated as class
    private String Name;
    private int fees;
}
