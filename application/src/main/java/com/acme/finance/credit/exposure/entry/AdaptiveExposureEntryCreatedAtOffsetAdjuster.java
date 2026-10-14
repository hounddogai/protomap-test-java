package com.acme.finance.credit.exposure.entry;

public record AdaptiveExposureEntryCreatedAtOffsetAdjuster(double weight) implements AdaptiveExposureEntryAdjuster {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(AdaptiveExposureEntry item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
