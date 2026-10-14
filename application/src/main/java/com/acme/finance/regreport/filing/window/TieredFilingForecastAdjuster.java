package com.acme.finance.regreport.filing.window;

import java.util.List;

public record TieredFilingForecastAdjuster(List<Double> bounds, List<Double> rates) implements FilingForecastStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FilingForecast item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
