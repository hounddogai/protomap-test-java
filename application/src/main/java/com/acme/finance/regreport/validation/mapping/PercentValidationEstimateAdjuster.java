package com.acme.finance.regreport.validation.mapping;

public record PercentValidationEstimateAdjuster(double percent) implements ValidationEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ValidationEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
