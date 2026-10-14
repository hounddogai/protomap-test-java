package com.acme.finance.closeops.journal.batch;

public record JournalBatchScoreOffsetAdjuster(double weight) implements JournalBatchAdjuster {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(JournalBatch item, double value) {
        return value + item.getScore() * weight;
    }
}
