package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.List;

public record PendingJournalAuditDescriptionLengthRule(int maxLength) implements PendingJournalAuditRule {
    @Override
    public List<String> check(PendingJournalAudit item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
