package org.ems.employee_manager_be.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.ems.employee_manager_be.enums.Designation;

import java.time.LocalDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "employees")
public class Employee {
    @Id
    private String id;// to add generated id  by db
    @NotBlank
    private String name;
    @NotNull
    private LocalDate dateOfJoining;
    @NotBlank
    @Email
    private String email;// need to have a regex validation
    @NotBlank
    private String city;
    private double salary;
    @NotNull
    private Designation designation;//needs specific set of designations ex:MANAGER, ASSOCIATE_DEVELOPER, DIRECTOR
    private String managerId;


}
