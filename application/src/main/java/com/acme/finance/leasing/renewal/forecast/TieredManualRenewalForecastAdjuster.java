package com.acme.finance.leasing.renewal.forecast;

import java.util.List;

public record TieredManualRenewalForecastAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ManualRenewalForecastAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ManualRenewalForecast item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
