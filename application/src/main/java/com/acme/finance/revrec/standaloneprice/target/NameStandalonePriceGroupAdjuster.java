package com.acme.finance.revrec.standaloneprice.target;

import java.util.Map;

public record NameStandalonePriceGroupAdjuster(Map<String, Double> factors) implements StandalonePriceGroupModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(StandalonePriceGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
