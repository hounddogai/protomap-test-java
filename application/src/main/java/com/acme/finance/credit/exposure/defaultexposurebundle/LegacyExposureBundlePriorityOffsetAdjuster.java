package com.acme.finance.credit.exposure.defaultexposurebundle;

public record LegacyExposureBundlePriorityOffsetAdjuster(double weight) implements LegacyExposureBundleAdjuster {
    @Override
    public String describe() {
        return String.format("plus priority times %s", weight);
    }

    @Override
    public double adjust(LegacyExposureBundle item, double value) {
        return value + (double) item.getPriority() * weight;
    }
}
