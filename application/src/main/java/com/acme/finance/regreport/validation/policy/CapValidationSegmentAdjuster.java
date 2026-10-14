package com.acme.finance.regreport.validation.policy;

public record CapValidationSegmentAdjuster(double cap) implements ValidationSegmentStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ValidationSegment item, double value) {
        return Math.min(value, cap);
    }
}
