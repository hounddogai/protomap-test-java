package com.acme.finance.leasing.lease.leasepreference;

import java.util.List;

public record TieredLeasePolicyAdjuster(List<Double> bounds, List<Double> rates) implements LeasePolicyAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LeasePolicy item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
