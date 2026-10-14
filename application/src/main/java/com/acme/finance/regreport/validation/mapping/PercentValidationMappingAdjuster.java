package com.acme.finance.regreport.validation.mapping;

public record PercentValidationMappingAdjuster(double percent) implements ValidationMappingAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ValidationMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
