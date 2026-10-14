package com.acme.finance.leasing.rightofuse.usetier;

import java.util.List;

public record TieredRightOfUseAllocationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RightOfUseAllocationFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RightOfUseAllocation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
