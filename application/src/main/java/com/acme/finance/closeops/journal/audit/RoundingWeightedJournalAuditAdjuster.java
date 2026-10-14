package com.acme.finance.closeops.journal.audit;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedJournalAuditAdjuster(double step) implements WeightedJournalAuditStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedJournalAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}
