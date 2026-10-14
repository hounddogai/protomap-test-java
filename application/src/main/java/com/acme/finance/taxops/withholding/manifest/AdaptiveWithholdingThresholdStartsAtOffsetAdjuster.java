package com.acme.finance.taxops.withholding.manifest;

public record AdaptiveWithholdingThresholdStartsAtOffsetAdjuster(
        double weight) implements AdaptiveWithholdingThresholdFactor {
    @Override
    public String describe() {
        return String.format("plus starts at times %s", weight);
    }

    @Override
    public double adjust(AdaptiveWithholdingThreshold item, double value) {
        return value + (double) item.getStartsAt() * weight;
    }
}
