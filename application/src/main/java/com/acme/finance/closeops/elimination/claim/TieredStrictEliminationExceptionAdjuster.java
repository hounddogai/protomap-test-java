package com.acme.finance.closeops.elimination.claim;

import java.util.List;

public record TieredStrictEliminationExceptionAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StrictEliminationExceptionModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StrictEliminationException item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
