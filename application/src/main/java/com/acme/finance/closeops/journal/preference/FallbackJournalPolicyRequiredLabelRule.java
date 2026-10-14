package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.List;

public record FallbackJournalPolicyRequiredLabelRule(String message) implements FallbackJournalPolicyRule {
    @Override
    public List<String> check(FallbackJournalPolicy item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
