package com.acme.finance.regreport.validation.digest;

public record RollingValidationSegmentLimitOffsetAdjuster(double weight) implements RollingValidationSegmentStep {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(RollingValidationSegment item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
