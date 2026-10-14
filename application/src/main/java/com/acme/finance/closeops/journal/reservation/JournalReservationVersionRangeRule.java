package com.acme.finance.closeops.journal.reservation;

import java.util.ArrayList;
import java.util.List;

public record JournalReservationVersionRangeRule(int min, int max) implements JournalReservationRule {
    @Override
    public List<String> check(JournalReservation item) {
        int value = item.getVersion();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("version %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("version %s is above %s", value, max));
        }
        return problems;
    }
}
