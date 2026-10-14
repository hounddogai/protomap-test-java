package com.acme.finance.leasing.lease.leaseplan;

import java.util.List;

public record TieredRegionalLeasePlanAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RegionalLeasePlanStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RegionalLeasePlan item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
