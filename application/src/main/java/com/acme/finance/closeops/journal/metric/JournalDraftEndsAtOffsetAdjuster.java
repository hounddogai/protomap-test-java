package com.acme.finance.closeops.journal.metric;

public record JournalDraftEndsAtOffsetAdjuster(double weight) implements JournalDraftFactor {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(JournalDraft item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
