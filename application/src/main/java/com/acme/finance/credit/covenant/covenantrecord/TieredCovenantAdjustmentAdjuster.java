package com.acme.finance.credit.covenant.covenantrecord;

import java.util.List;

public record TieredCovenantAdjustmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CovenantAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CovenantAdjustment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
