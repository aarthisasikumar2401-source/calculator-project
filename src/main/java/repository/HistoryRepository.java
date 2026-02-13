package com.example.calculator.repository;
import com.example.calculator.model.History;
import org.springframework.data.mongodb.repository.MongoRepository;
public interface HistoryRepository extends MongoRepository<History,String>{

}