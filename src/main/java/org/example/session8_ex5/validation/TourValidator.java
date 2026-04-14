package org.example.session8_ex5.validation;
import jakarta.validation.*;
import org.example.session8_ex5.dto.TourDto;

public class TourValidator implements ConstraintValidator<TourConstraint, TourDto> {
    @Override
    public boolean isValid(TourDto dto, ConstraintValidatorContext context) {
        boolean valid = true;
        if (dto.getChildPrice() > dto.getAdultPrice()) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Giá trẻ em không được lớn hơn giá người lớn")
                    .addPropertyNode("childPrice").addConstraintViolation();
            valid = false;
        }
        if (dto.getStartDate() != null && dto.getEndDate() != null && !dto.getEndDate().isAfter(dto.getStartDate())) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Ngày kết thúc phải sau ngày khởi hành")
                    .addPropertyNode("endDate").addConstraintViolation();
            valid = false;
        }
        return valid;
    }
}