package com.acme.finance.closeops.journal.reservation;

import java.util.ArrayList;
import java.util.List;

public record JournalReservationCodeLengthRule(int maxLength) implements JournalReservationRule {
    @Override
    public List<String> check(JournalReservation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
