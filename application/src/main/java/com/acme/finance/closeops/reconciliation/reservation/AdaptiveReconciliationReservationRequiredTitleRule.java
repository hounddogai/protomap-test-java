package com.acme.finance.closeops.reconciliation.reservation;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveReconciliationReservationRequiredTitleRule(
        String message) implements AdaptiveReconciliationReservationRule {
    @Override
    public List<String> check(AdaptiveReconciliationReservation item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
