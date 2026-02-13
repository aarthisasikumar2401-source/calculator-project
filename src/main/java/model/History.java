package com.example.calculator.model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
@Document(collection="history")
public class History{
    @Id
    private String id;
    private String expression;
    private String result;
    public History(){}
    public History(String expression,String result){
        this.expression=expression;
        this.result=result;
    }
    public String getId(){
        return id;
    }
    public void setId(String id){
        this.id=id;
    }
    public String getExpression(){
        return expression;
    }
    public void setExpression(String expression){
        this.expression=expression;
    }
    public String getResult(){
        return result;
    }
    public void setResult(String result){
        this.result=result;
    }

}