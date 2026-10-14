package com.acme.finance.closeops.journal.preference;

import java.util.Map;

public record NamePendingJournalAuditAdjuster(Map<String, Double> factors) implements PendingJournalAuditFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PendingJournalAudit item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
