package com.acme.finance.taxops.taxlot.preference;

import java.util.Map;

public record TitleSeasonalTaxLotForecastAdjuster(Map<String, Double> factors) implements SeasonalTaxLotForecastStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(SeasonalTaxLotForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
