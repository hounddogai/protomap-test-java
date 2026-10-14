package com.acme.finance.revrec.standaloneprice.rule;

import java.util.Map;

public record CategoryStandalonePriceSlotAdjuster(Map<String, Double> factors) implements StandalonePriceSlotAdjuster {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(StandalonePriceSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
