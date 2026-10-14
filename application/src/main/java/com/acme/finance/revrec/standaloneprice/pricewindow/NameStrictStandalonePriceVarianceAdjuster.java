package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.Map;

public record NameStrictStandalonePriceVarianceAdjuster(
        Map<String, Double> factors) implements StrictStandalonePriceVarianceAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(StrictStandalonePriceVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
