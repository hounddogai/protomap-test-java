package com.acme.finance.closeops.journal.forecast;

import java.util.List;

public record TieredBatchedJournalDraftAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BatchedJournalDraftModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BatchedJournalDraft item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
