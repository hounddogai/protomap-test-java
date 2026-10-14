package com.acme.finance.revrec.billing.billingsegment;

import java.util.List;

public record TieredBillingForecastAdjuster(List<Double> bounds, List<Double> rates) implements BillingForecastFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BillingForecast item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
