package com.acme.finance.fpna.driver.variance;

public record CappedDriverVarianceThresholdOffsetAdjuster(double weight) implements CappedDriverVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(CappedDriverVariance item, double value) {
        return value + item.getThreshold() * weight;
    }
}
