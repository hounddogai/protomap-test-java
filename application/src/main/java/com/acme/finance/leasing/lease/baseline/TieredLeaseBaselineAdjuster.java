package com.acme.finance.leasing.lease.baseline;

import java.util.List;

public record TieredLeaseBaselineAdjuster(List<Double> bounds, List<Double> rates) implements LeaseBaselineFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LeaseBaseline item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
