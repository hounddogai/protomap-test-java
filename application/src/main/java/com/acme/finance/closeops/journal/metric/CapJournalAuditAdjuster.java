package com.acme.finance.closeops.journal.metric;

public record CapJournalAuditAdjuster(double cap) implements JournalAuditStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(JournalAudit item, double value) {
        return Math.min(value, cap);
    }
}
