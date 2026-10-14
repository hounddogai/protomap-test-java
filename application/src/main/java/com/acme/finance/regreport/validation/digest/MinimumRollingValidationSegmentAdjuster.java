package com.acme.finance.regreport.validation.digest;

public record MinimumRollingValidationSegmentAdjuster(double minimum) implements RollingValidationSegmentStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingValidationSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
