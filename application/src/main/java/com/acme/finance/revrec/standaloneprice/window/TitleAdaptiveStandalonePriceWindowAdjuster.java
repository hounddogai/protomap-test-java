package com.acme.finance.revrec.standaloneprice.window;

import java.util.Map;

public record TitleAdaptiveStandalonePriceWindowAdjuster(
        Map<String, Double> factors) implements AdaptiveStandalonePriceWindowFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(AdaptiveStandalonePriceWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
