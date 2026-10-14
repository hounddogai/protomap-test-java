package com.acme.finance.regreport.filing.window;

import java.util.Map;

public record TitleFilingForecastAdjuster(Map<String, Double> factors) implements FilingForecastStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(FilingForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
