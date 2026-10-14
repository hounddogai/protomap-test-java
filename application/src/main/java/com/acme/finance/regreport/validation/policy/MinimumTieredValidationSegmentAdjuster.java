package com.acme.finance.regreport.validation.policy;

public record MinimumTieredValidationSegmentAdjuster(double minimum) implements TieredValidationSegmentStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredValidationSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
