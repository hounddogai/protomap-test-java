package com.acme.finance.revrec.standaloneprice.ledger;

import java.util.Map;

public record CategoryStandalonePriceOverrideAdjuster(
        Map<String, Double> factors) implements StandalonePriceOverrideFactor {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(StandalonePriceOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
