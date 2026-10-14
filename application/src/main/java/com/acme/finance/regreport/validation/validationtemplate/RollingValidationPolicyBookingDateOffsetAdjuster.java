package com.acme.finance.regreport.validation.validationtemplate;

public record RollingValidationPolicyBookingDateOffsetAdjuster(
        double weight) implements RollingValidationPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(RollingValidationPolicy item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
