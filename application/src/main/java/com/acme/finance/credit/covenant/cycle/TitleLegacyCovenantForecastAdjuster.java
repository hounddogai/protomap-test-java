package com.acme.finance.credit.covenant.cycle;

import java.util.Map;

public record TitleLegacyCovenantForecastAdjuster(Map<String, Double> factors) implements LegacyCovenantForecastFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(LegacyCovenantForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
