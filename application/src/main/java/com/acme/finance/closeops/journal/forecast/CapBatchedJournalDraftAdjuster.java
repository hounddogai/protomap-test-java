package com.acme.finance.closeops.journal.forecast;

public record CapBatchedJournalDraftAdjuster(double cap) implements BatchedJournalDraftModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedJournalDraft item, double value) {
        return Math.min(value, cap);
    }
}
