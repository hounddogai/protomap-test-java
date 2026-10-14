package com.acme.finance.closeops.journal.score;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingJournalThresholdAdjuster(double step) implements JournalThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(JournalThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
