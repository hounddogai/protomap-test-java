package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.List;

public record PendingJournalAuditPriorityRangeRule(int min, int max) implements PendingJournalAuditRule {
    @Override
    public List<String> check(PendingJournalAudit item) {
        int value = item.getPriority();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("priority %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
