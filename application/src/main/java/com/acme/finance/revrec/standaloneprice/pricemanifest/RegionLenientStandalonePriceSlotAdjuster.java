package com.acme.finance.revrec.standaloneprice.pricemanifest;

import java.util.Map;

public record RegionLenientStandalonePriceSlotAdjuster(
        Map<String, Double> factors) implements LenientStandalonePriceSlotModifier {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(LenientStandalonePriceSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
