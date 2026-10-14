package com.acme.finance.leasing.renewal.claim;

import java.util.List;

public record TieredRenewalEntryAdjuster(List<Double> bounds, List<Double> rates) implements RenewalEntryStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RenewalEntry item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
