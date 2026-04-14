package org.example.session8_ex5.validation;
import jakarta.validation.*;
import java.lang.annotation.*;

@Target({ElementType.TYPE}) @Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = TourValidator.class) @Documented
public @interface TourConstraint {
    String message() default "Dữ liệu Tour không hợp lệ";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}