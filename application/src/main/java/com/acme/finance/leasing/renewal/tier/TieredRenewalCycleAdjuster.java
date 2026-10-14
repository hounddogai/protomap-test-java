package com.acme.finance.leasing.renewal.tier;

import java.util.List;

public record TieredRenewalCycleAdjuster(List<Double> bounds, List<Double> rates) implements RenewalCycleFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RenewalCycle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
