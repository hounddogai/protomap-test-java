package com.acme.finance.closeops.reconciliation.rule;

import java.util.List;

public record TieredReconciliationReservationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ReconciliationReservationAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ReconciliationReservation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
