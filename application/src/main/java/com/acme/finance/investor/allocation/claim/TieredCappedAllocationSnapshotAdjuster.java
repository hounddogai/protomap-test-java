package com.acme.finance.investor.allocation.claim;

import java.util.List;

public record TieredCappedAllocationSnapshotAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CappedAllocationSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CappedAllocationSnapshot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
