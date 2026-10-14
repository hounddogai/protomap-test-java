package com.acme.finance.closeops.journal.preference;

public record PendingJournalAuditPriorityOffsetAdjuster(double weight) implements PendingJournalAuditFactor {
    @Override
    public String describe() {
        return String.format("plus priority times %s", weight);
    }

    @Override
    public double adjust(PendingJournalAudit item, double value) {
        return value + (double) item.getPriority() * weight;
    }
}
