package com.acme.finance.regreport.validation.rollup;

public record ValidationThresholdRevisionOffsetAdjuster(double weight) implements ValidationThresholdModifier {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(ValidationThreshold item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
