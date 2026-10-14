package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingJournalAuditAdjuster(double step) implements PendingJournalAuditFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingJournalAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}
