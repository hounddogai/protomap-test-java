package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedJournalDraftAdjuster(double step) implements BatchedJournalDraftModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedJournalDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
