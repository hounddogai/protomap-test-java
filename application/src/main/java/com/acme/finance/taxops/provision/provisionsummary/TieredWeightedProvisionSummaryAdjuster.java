package com.acme.finance.taxops.provision.provisionsummary;

import java.util.List;

public record TieredWeightedProvisionSummaryAdjuster(
        List<Double> bounds,
        List<Double> rates) implements WeightedProvisionSummaryFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(WeightedProvisionSummary item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
