package com.acme.finance.closeops.journal.batch;

public record PercentJournalBatchAdjuster(double percent) implements JournalBatchAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(JournalBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
