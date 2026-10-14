package com.acme.finance.investor.nav.navcheckpoint;

import java.util.Map;

public record LabelNavForecastAdjuster(Map<String, Double> factors) implements NavForecastStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(NavForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
