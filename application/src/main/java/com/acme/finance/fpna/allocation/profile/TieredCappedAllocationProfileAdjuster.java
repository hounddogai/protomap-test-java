package com.acme.finance.fpna.allocation.profile;

import java.util.List;

public record TieredCappedAllocationProfileAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CappedAllocationProfileModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CappedAllocationProfile item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
