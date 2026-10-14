package com.acme.finance.regreport.validation.policy;

public record ValidationSegmentQuantityOffsetAdjuster(double weight) implements ValidationSegmentStep {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(ValidationSegment item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
