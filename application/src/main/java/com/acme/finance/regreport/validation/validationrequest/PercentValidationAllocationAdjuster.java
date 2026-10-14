package com.acme.finance.regreport.validation.validationrequest;

public record PercentValidationAllocationAdjuster(double percent) implements ValidationAllocationFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ValidationAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
