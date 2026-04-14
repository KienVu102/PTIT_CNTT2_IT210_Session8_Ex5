package org.example.session8_ex5.dto;
import jakarta.validation.constraints.*;
import org.example.session8_ex5.validation.TourConstraint;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

@TourConstraint
public class TourDto {
    @Pattern(regexp = "^(VN_|INT_)\\d{5}$", message = "Mã tour phải bắt đầu bằng VN_ hoặc INT_ kèm 5 chữ số")
    private String tourCode;

    @Positive(message = "Giá người lớn phải > 0")
    private double adultPrice;

    @Positive(message = "Giá trẻ em phải > 0")
    private double childPrice;

    @FutureOrPresent(message = "Ngày khởi hành không được ở quá khứ")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    public String getTourCode() { return tourCode; }
    public void setTourCode(String tourCode) { this.tourCode = tourCode; }
    public double getAdultPrice() { return adultPrice; }
    public void setAdultPrice(double adultPrice) { this.adultPrice = adultPrice; }
    public double getChildPrice() { return childPrice; }
    public void setChildPrice(double childPrice) { this.childPrice = childPrice; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
}