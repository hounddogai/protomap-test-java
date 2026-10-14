package com.acme.finance.investor.allocation.metric;

import java.util.List;

public record TieredRegionalAllocationItemAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RegionalAllocationItemStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RegionalAllocationItem item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
