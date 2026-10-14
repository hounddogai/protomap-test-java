package com.acme.finance.cashmgmt.cashposition.checkpoint;

import java.util.List;

public record TieredCashPositionWindowAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CashPositionWindowModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CashPositionWindow item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
