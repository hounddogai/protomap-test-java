package com.acme.finance.credit.exposure.threshold;

public record ExposureThresholdDiscountOffsetAdjuster(double weight) implements ExposureThresholdFactor {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(ExposureThreshold item, double value) {
        return value + item.getDiscount() * weight;
    }
}
