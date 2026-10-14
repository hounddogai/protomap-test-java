package com.acme.finance.cashmgmt.cashposition.metric;

import java.util.List;

public record TieredCashPositionSnapshotAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CashPositionSnapshotStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CashPositionSnapshot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
