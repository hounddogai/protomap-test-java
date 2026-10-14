package com.acme.finance.credit.exposure.overrideitem;

public record ExposureOverrideQuantityOffsetAdjuster(double weight) implements ExposureOverrideFactor {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(ExposureOverride item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
