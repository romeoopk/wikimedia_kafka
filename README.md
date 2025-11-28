Project Overview : A real-time data streaming pipeline that captures live Wikimedia recent changes events, publishes them to Apache Kafka, consumes the events, and persists them into a MySQL database for storage and further analysis.

Architecture : Wikimedia Event Stream → Kafka Producer → Kafka Broker → Kafka Consumer → MySQL Database

Producer: Connects to Wikimedia’s real-time API and streams data into Kafka.
Kafka Broker: Acts as the message queue for storing and forwarding events.
Consumer: Subscribes to Kafka topics, consumes events, and saves them in MySQL.
MySQL: Stores event data for querying, analytics, or further processing.

<h2>Start Zookeeper</h2><p>
bin/zookeeper-server-start.sh config/zookeeper.properties

<h2>Start Kafka broker</h2>
bin/kafka-server-start.sh config/server.properties

<h2>Setup MySQL Database</h2>

CREATE DATABASE wikimedia;<br/>
Update your application.properties of 'kafka-consumer-database' module with MySQL credentials:<br/>
spring.datasource.url=jdbc:mysql://localhost:3306/wikimedia<br/>
spring.datasource.username=root<br/>
spring.datasource.password=yourpassword<br/>
spring.jpa.hibernate.ddl-auto=update<br/>
Run the Application<br/>
mvn spring-boot:run<br/>
Sample Data Stored in MySQL<br/>

ID Wikimedia Data (JSON)<br/>
1 {"id":123,"title":"Main Page","timestamp":"2025-08-29T10:15:30Z","user":"ExampleUser"}

<h2>Use Cases</h2>

Real-time monitoring of Wikimedia edits<br/>
Building streaming ETL pipelines<br/>