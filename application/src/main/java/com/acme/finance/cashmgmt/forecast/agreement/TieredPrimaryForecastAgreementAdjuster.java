package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.List;

public record TieredPrimaryForecastAgreementAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryForecastAgreementStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryForecastAgreement item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
