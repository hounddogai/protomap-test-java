package com.acme.finance.closeops.journal.audit;

public record WeightedJournalAuditStartsAtOffsetAdjuster(double weight) implements WeightedJournalAuditStep {
    @Override
    public String describe() {
        return String.format("plus starts at times %s", weight);
    }

    @Override
    public double adjust(WeightedJournalAudit item, double value) {
        return value + (double) item.getStartsAt() * weight;
    }
}
