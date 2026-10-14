package com.acme.finance.credit.exposure.entry;

public record TieredExposureQuotaFxRateOffsetAdjuster(double weight) implements TieredExposureQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(TieredExposureQuota item, double value) {
        return value + item.getFxRate() * weight;
    }
}
