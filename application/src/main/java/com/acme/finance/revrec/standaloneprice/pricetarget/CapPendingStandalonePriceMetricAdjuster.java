package com.acme.finance.revrec.standaloneprice.pricetarget;

public record CapPendingStandalonePriceMetricAdjuster(double cap) implements PendingStandalonePriceMetricAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingStandalonePriceMetric item, double value) {
        return Math.min(value, cap);
    }
}
