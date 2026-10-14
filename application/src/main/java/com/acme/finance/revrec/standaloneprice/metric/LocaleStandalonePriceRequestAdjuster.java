package com.acme.finance.revrec.standaloneprice.metric;

import java.util.Map;

public record LocaleStandalonePriceRequestAdjuster(
        Map<String, Double> factors) implements StandalonePriceRequestFactor {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(StandalonePriceRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
