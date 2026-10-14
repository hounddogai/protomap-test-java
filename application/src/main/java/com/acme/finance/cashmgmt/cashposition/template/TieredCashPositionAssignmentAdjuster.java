package com.acme.finance.cashmgmt.cashposition.template;

import java.util.List;

public record TieredCashPositionAssignmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CashPositionAssignmentStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CashPositionAssignment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
