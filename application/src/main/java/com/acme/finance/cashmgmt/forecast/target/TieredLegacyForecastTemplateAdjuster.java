package com.acme.finance.cashmgmt.forecast.target;

import java.util.List;

public record TieredLegacyForecastTemplateAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LegacyForecastTemplateFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LegacyForecastTemplate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
