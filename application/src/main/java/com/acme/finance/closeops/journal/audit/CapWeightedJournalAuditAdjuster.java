package com.acme.finance.closeops.journal.audit;

public record CapWeightedJournalAuditAdjuster(double cap) implements WeightedJournalAuditStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedJournalAudit item, double value) {
        return Math.min(value, cap);
    }
}
