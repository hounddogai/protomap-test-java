package com.acme.finance.regreport.validation.digest;

public record CapRollingValidationSegmentAdjuster(double cap) implements RollingValidationSegmentStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingValidationSegment item, double value) {
        return Math.min(value, cap);
    }
}
