package com.acme.finance.regreport.validation.target;

public record PercentValidationTargetAdjuster(double percent) implements ValidationTargetModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ValidationTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
