package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.List;

public record PendingJournalAuditRequiredDescriptionRule(String message) implements PendingJournalAuditRule {
    @Override
    public List<String> check(PendingJournalAudit item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
