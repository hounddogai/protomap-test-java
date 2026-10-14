package com.acme.finance.revrec.standaloneprice.window;

import java.util.Map;

public record NameGlobalStandalonePriceSlotAdjuster(
        Map<String, Double> factors) implements GlobalStandalonePriceSlotModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(GlobalStandalonePriceSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
