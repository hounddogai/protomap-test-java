package com.acme.finance.closeops.consolidation.reservation;

import java.util.ArrayList;
import java.util.List;

public record PrimaryConsolidationReservationRequiredCodeRule(
        String message) implements PrimaryConsolidationReservationRule {
    @Override
    public List<String> check(PrimaryConsolidationReservation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
