package com.acme.finance.revrec.standaloneprice.pricetarget;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingStandalonePriceMetricAdjuster(
        double step) implements PendingStandalonePriceMetricAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingStandalonePriceMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
