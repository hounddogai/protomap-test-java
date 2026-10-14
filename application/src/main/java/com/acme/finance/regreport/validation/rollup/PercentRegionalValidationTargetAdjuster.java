package com.acme.finance.regreport.validation.rollup;

public record PercentRegionalValidationTargetAdjuster(double percent) implements RegionalValidationTargetStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalValidationTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
