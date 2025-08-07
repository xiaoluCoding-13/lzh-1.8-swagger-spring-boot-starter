

# lzh-1.8-swagger-spring-boot-starter

An auto-configuration starter that simplifies Swagger configuration in Spring Boot projects. This project aims to provide out-of-the-box Swagger integration for Spring Boot-based applications.

## Features
- Automatic configuration of Swagger2 and Swagger Bootstrap UI
- Support for multiple Docket configurations, with customizable information for each API group
- Provides global operation parameter configuration support
- Supports request handler filtering based on package paths

## Usage Instructions

### Configuration Properties
All configurations should be prefixed with `lzh.swagger` in either `application.yml` or `application.properties`.

#### Example Configuration
```yaml
lzh:
  swagger:
    enabled: true
    host: "localhost:8080"
    docket:
      v1-api:
        title: "API V1"
        desc: "Interface documentation description"
        version: "1.0.0"
        license: "Apache License"
        licenseUrl: "http://www.apache.org/licenses/LICENSE-2.0"
        termsOfServiceUrl: "http://example.com/terms"
        contact:
          name: "Developer Name"
          url: "http://example.com"
          email: "developer@example.com"
        basePackage: "com.example.api.v1"
        basePath:
          - "/api/v1/**"
        excludePath:
          - "/api/v1/exclude/**"
        globalOperationParameters:
          - name: "Authorization"
            desc: "Bearer Token"
            modelRef: "string"
            parameterType: "header"
            require: true
```

### Building and Running
- Dependency management uses Maven, configured via `pom.xml`
- Project compilation output is `target/lzh-1.8-swagger-spring-boot-starter-1.0.0.jar`
- Ensures compatibility with Spring Boot 2.x versions

## Project Structure
- `LzhSwaggerConfig`: Main configuration class that defines Swagger Beans and implements auto-configuration logic
- `SwaggerProperties`: Configuration properties binding class that defines all configurable options
- `LzhRequestHandlerSelectors`: Provides custom request handler selection logic

## Contributor Guidelines
- Fork the repository and create a new branch for development
- Ensure appropriate unit tests are added
- Keep code clean and conform to coding standards before submitting a Pull Request

## License
This project is licensed under the Apache License 2.0. Please review the complete license file in the source code repository.