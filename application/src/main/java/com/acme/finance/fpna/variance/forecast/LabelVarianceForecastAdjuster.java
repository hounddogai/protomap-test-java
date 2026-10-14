package com.acme.finance.fpna.variance.forecast;

import java.util.Map;

public record LabelVarianceForecastAdjuster(Map<String, Double> factors) implements VarianceForecastAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(VarianceForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
