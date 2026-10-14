package com.acme.finance.leasing.rightofuse.preference;

import java.util.List;

public record TieredFallbackRightOfUseBudgetAdjuster(
        List<Double> bounds,
        List<Double> rates) implements FallbackRightOfUseBudgetStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FallbackRightOfUseBudget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
