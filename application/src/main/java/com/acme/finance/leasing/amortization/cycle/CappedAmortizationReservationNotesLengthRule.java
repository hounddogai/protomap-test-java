package com.acme.finance.leasing.amortization.cycle;

import java.util.ArrayList;
import java.util.List;

public record CappedAmortizationReservationNotesLengthRule(int maxLength) implements CappedAmortizationReservationRule {
    @Override
    public List<String> check(CappedAmortizationReservation item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
