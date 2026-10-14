package com.acme.finance.closeops.journal.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientJournalThresholdAdjuster(double step) implements LenientJournalThresholdFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientJournalThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
