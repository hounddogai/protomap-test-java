package com.acme.finance.closeops.journal.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingJournalAuditAdjuster(double step) implements JournalAuditStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(JournalAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}
