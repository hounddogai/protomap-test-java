package com.acme.finance.closeops.journal.batch;

public record CapJournalBatchAdjuster(double cap) implements JournalBatchAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(JournalBatch item, double value) {
        return Math.min(value, cap);
    }
}
