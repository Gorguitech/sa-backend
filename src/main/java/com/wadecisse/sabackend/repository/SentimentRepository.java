package com.wadecisse.sabackend.repository;

import com.wadecisse.sabackend.entites.Sentiment;
import com.wadecisse.sabackend.enums.TypeSentiment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface SentimentRepository  extends JpaRepository<Sentiment, Integer > {
    List<Sentiment> findByType(TypeSentiment type);

}
