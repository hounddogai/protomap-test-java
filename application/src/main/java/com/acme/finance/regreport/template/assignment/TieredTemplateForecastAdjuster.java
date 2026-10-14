package com.acme.finance.regreport.template.assignment;

import java.util.List;

public record TieredTemplateForecastAdjuster(
        List<Double> bounds,
        List<Double> rates) implements TemplateForecastAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TemplateForecast item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
