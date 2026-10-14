package com.acme.finance.regreport.validation.target;

public record PercentValidationTierAdjuster(double percent) implements ValidationTierFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ValidationTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
