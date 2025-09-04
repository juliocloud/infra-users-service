package users_service.com.infra.users_service.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class User {
    private UUID id;
    private String firstName;
    private String lastName;
    private String emailName;
    private String emailDomain;
    private String cpfCnpj;
    private LocalDateTime createdDate;
    private LocalDateTime modifiedDate;
    private String zipCode;
}
