package com.acme.finance.credit.exposure.segment;

public record BatchedExposureBundleScoreOffsetAdjuster(double weight) implements BatchedExposureBundleAdjuster {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(BatchedExposureBundle item, double value) {
        return value + item.getScore() * weight;
    }
}
