package com.acme.finance.closeops.journal.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingJournalDigestAdjuster(double step) implements PendingJournalDigestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingJournalDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
