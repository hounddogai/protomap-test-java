package com.acme.finance.taxops.withholding.reservation;

import java.util.ArrayList;
import java.util.List;

public record WithholdingReservationRequiredNotesRule(String message) implements WithholdingReservationRule {
    @Override
    public List<String> check(WithholdingReservation item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
