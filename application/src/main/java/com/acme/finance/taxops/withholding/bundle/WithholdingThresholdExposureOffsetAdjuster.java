package com.acme.finance.taxops.withholding.bundle;

public record WithholdingThresholdExposureOffsetAdjuster(double weight) implements WithholdingThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(WithholdingThreshold item, double value) {
        return value + item.getExposure() * weight;
    }
}
