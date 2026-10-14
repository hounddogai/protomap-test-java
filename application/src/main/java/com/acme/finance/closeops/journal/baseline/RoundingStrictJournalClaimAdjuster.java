package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictJournalClaimAdjuster(double step) implements StrictJournalClaimAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictJournalClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
