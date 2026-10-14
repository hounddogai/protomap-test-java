package com.acme.finance.closeops.journal.metric;

public record MinimumJournalAuditAdjuster(double minimum) implements JournalAuditStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(JournalAudit item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
