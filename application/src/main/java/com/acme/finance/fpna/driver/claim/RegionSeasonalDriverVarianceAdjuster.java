package com.acme.finance.fpna.driver.claim;

import java.util.Map;

public record RegionSeasonalDriverVarianceAdjuster(
        Map<String, Double> factors) implements SeasonalDriverVarianceFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(SeasonalDriverVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
