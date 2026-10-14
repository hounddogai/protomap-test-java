package com.acme.finance.credit.exposure.variance;

import java.util.Map;

public record NameExposureForecastAdjuster(Map<String, Double> factors) implements ExposureForecastFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(ExposureForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
