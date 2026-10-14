package com.acme.finance.regreport.validation.mapping;

public record PercentRegionalValidationSegmentAdjuster(double percent) implements RegionalValidationSegmentModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalValidationSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
