package com.acme.finance.revrec.standaloneprice.pricetarget;

import java.util.Map;

public record LabelStandalonePriceWindowAdjuster(Map<String, Double> factors) implements StandalonePriceWindowModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(StandalonePriceWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
