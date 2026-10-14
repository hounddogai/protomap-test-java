package com.acme.finance.closeops.journal.policy;

import java.util.ArrayList;
import java.util.List;

public record JournalPolicyBookingDateRangeRule(int min, int max) implements JournalPolicyRule {
    @Override
    public List<String> check(JournalPolicy item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
