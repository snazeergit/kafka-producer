## How to run it.

1. Start a local Kafka broker (the official Apache Kafka image starts a single-node KRaft broker with the default configuration):
This command break down is in Notes.md

   ```bash
   docker network create kafka-net
   
   docker run -d --rm --name kafka \
   --network kafka-net \
   -p 9092:9092 \
   apache/kafka:4.4.0
   
   docker run -d --rm --name kafka-ui \
   --network kafka-net \
   -p 8081:8080 \
   -e KAFKA_CLUSTERS_0_NAME=local \
   -e KAFKA_CLUSTERS_0_BOOTSTRAPSERVERS=kafka:9092 \
   provectuslabs/kafka-ui:latest
   ```

2. In another terminal, start Spring Boot:

   ```bash
   mvn spring-boot:run
   ```

3. Publish an order:

   ```bash
   curl --location 'http://localhost:8080/api/v1/event/user'
   ```
4. Stop Containers:

   ```bash
   docker stop kafka kafka-ui
   docker network rm kafka-net
   ```