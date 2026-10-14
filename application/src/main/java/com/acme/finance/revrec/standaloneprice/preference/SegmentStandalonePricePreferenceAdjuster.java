package com.acme.finance.revrec.standaloneprice.preference;

import java.util.Map;

public record SegmentStandalonePricePreferenceAdjuster(
        Map<String, Double> factors) implements StandalonePricePreferenceFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(StandalonePricePreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
