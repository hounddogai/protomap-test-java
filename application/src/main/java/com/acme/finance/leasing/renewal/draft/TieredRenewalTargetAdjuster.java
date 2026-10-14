package com.acme.finance.leasing.renewal.draft;

import java.util.List;

public record TieredRenewalTargetAdjuster(List<Double> bounds, List<Double> rates) implements RenewalTargetFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RenewalTarget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
