package com.acme.finance.spendctl.spendlimit.allocation;

import java.util.List;

public record TieredSpendLimitAllocationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SpendLimitAllocationFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SpendLimitAllocation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
