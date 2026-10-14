package com.acme.finance.regreport.validation.segment;

public record PercentValidationBaselineAdjuster(double percent) implements ValidationBaselineStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ValidationBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
