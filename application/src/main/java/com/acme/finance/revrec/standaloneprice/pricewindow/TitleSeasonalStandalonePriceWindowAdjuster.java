package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.Map;

public record TitleSeasonalStandalonePriceWindowAdjuster(
        Map<String, Double> factors) implements SeasonalStandalonePriceWindowFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(SeasonalStandalonePriceWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
