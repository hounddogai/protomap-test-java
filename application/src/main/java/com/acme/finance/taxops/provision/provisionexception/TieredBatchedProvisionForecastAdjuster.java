package com.acme.finance.taxops.provision.provisionexception;

import java.util.List;

public record TieredBatchedProvisionForecastAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BatchedProvisionForecastModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BatchedProvisionForecast item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
