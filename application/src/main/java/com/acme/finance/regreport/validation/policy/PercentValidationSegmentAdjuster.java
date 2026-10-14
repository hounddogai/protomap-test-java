package com.acme.finance.regreport.validation.policy;

public record PercentValidationSegmentAdjuster(double percent) implements ValidationSegmentStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ValidationSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
