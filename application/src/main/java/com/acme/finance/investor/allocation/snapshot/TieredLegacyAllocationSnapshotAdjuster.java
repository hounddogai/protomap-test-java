package com.acme.finance.investor.allocation.snapshot;

import java.util.List;

public record TieredLegacyAllocationSnapshotAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LegacyAllocationSnapshotModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LegacyAllocationSnapshot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
