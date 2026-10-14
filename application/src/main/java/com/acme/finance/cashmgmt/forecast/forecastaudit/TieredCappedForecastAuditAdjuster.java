package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.List;

public record TieredCappedForecastAuditAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CappedForecastAuditStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CappedForecastAudit item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
