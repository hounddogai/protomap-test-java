package com.acme.finance.closeops.journal.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingJournalDigestAdjuster(double step) implements JournalDigestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(JournalDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
