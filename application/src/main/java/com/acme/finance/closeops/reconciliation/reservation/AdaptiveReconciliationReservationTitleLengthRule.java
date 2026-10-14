package com.acme.finance.closeops.reconciliation.reservation;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveReconciliationReservationTitleLengthRule(
        int maxLength) implements AdaptiveReconciliationReservationRule {
    @Override
    public List<String> check(AdaptiveReconciliationReservation item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
