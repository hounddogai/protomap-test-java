package com.acme.finance.closeops.journal.preference;

public record CapPendingJournalAuditAdjuster(double cap) implements PendingJournalAuditFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingJournalAudit item, double value) {
        return Math.min(value, cap);
    }
}
