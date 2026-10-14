package com.acme.finance.closeops.journal.policy;

import java.util.ArrayList;
import java.util.List;

public record JournalPolicyRequiredNotesRule(String message) implements JournalPolicyRule {
    @Override
    public List<String> check(JournalPolicy item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
