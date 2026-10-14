package com.acme.finance.closeops.journal.reservation;

import java.util.ArrayList;
import java.util.List;

public record JournalReservationRequiredPhoneRule(String message) implements JournalReservationRule {
    @Override
    public List<String> check(JournalReservation item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
