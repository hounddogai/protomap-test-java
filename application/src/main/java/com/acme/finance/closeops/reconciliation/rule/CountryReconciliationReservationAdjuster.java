package com.acme.finance.closeops.reconciliation.rule;

import java.util.Map;

public record CountryReconciliationReservationAdjuster(
        Map<String, Double> factors) implements ReconciliationReservationAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(ReconciliationReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
