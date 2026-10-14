package com.acme.finance.credit.exposure.forecast;

public record ExposureEntryLimitOffsetAdjuster(double weight) implements ExposureEntryFactor {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(ExposureEntry item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
