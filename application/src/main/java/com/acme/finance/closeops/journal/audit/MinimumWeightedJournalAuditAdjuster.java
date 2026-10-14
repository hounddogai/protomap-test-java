package com.acme.finance.closeops.journal.audit;

public record MinimumWeightedJournalAuditAdjuster(double minimum) implements WeightedJournalAuditStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedJournalAudit item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
