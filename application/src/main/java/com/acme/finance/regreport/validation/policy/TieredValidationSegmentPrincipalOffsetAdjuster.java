package com.acme.finance.regreport.validation.policy;

public record TieredValidationSegmentPrincipalOffsetAdjuster(double weight) implements TieredValidationSegmentStep {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(TieredValidationSegment item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
