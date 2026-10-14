package com.acme.finance.leasing.amortization.cycle;

import java.util.ArrayList;
import java.util.List;

public record CappedAmortizationReservationRequiredNotesRule(
        String message) implements CappedAmortizationReservationRule {
    @Override
    public List<String> check(CappedAmortizationReservation item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
