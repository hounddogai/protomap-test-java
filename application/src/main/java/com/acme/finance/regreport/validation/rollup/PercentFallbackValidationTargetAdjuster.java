package com.acme.finance.regreport.validation.rollup;

public record PercentFallbackValidationTargetAdjuster(double percent) implements FallbackValidationTargetModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackValidationTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
