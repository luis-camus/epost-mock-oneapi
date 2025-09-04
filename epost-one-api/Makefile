app-build: 
	cd status && \
	mvnw clean package -DskipTests && \
	docker build -t status-app .

app-run:
	cd status && \
	docker run -d -p 8080:8080 status-app