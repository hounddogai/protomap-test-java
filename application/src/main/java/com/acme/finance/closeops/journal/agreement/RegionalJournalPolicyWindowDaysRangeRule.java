package com.acme.finance.closeops.journal.agreement;

import java.util.ArrayList;
import java.util.List;

public record RegionalJournalPolicyWindowDaysRangeRule(int min, int max) implements RegionalJournalPolicyRule {
    @Override
    public List<String> check(RegionalJournalPolicy item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
