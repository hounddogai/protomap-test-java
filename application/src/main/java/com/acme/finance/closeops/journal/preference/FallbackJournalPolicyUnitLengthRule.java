package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.List;

public record FallbackJournalPolicyUnitLengthRule(int maxLength) implements FallbackJournalPolicyRule {
    @Override
    public List<String> check(FallbackJournalPolicy item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
