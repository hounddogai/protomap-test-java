package com.acme.finance.leasing.renewal.entry;

import java.util.List;

public record TieredRenewalGroupAdjuster(List<Double> bounds, List<Double> rates) implements RenewalGroupAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RenewalGroup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
