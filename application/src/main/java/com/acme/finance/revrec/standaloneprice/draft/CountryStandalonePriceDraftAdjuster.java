package com.acme.finance.revrec.standaloneprice.draft;

import java.util.Map;

public record CountryStandalonePriceDraftAdjuster(Map<String, Double> factors) implements StandalonePriceDraftAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(StandalonePriceDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
