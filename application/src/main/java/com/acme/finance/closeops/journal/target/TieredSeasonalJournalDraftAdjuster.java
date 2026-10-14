package com.acme.finance.closeops.journal.target;

import java.util.List;

public record TieredSeasonalJournalDraftAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalJournalDraftFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalJournalDraft item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
