package com.acme.finance.closeops.journal.batch;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingJournalBatchAdjuster(double step) implements JournalBatchAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(JournalBatch item, double value) {
        return Numbers.roundTo(value, step);
    }
}
