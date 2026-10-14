package com.acme.finance.regreport.validation.validationrequest;

public record CapRegionalValidationVarianceAdjuster(double cap) implements RegionalValidationVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalValidationVariance item, double value) {
        return Math.min(value, cap);
    }
}
