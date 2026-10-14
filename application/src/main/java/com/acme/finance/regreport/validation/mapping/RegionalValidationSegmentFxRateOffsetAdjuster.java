package com.acme.finance.regreport.validation.mapping;

public record RegionalValidationSegmentFxRateOffsetAdjuster(
        double weight) implements RegionalValidationSegmentModifier {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(RegionalValidationSegment item, double value) {
        return value + item.getFxRate() * weight;
    }
}
