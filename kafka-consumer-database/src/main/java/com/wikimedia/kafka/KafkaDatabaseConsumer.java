package com.wikimedia.kafka;

import com.wikimedia.kafka.entity.WikimediaData;
import com.wikimedia.kafka.repository.WikimediaDataRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaDatabaseConsumer {

    private static final Logger LOGGER = LoggerFactory.getLogger(KafkaDatabaseConsumer.class);
    private final WikimediaDataRepository wikimediaDataRepository;

    @KafkaListener(topics = "wikimedia-recentChange", groupId = "myGroup")
    public void consume(String eventMessage){
        LOGGER.info(String.format("Event Message Received -> %s", eventMessage));

        WikimediaData wikimediaData = new WikimediaData();
        wikimediaData.setWikimediaData(eventMessage);

        wikimediaDataRepository.save(wikimediaData);
    }

}
