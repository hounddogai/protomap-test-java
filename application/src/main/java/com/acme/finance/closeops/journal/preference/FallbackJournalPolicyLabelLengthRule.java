package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.List;

public record FallbackJournalPolicyLabelLengthRule(int maxLength) implements FallbackJournalPolicyRule {
    @Override
    public List<String> check(FallbackJournalPolicy item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
