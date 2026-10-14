package com.acme.finance.closeops.reconciliation.reservation;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveReconciliationReservationTaxRateRangeRule(
        double min,
        double max) implements AdaptiveReconciliationReservationRule {
    @Override
    public List<String> check(AdaptiveReconciliationReservation item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
