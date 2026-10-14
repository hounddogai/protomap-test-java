package com.acme.finance.closeops.journal.schedule;

import java.util.List;

public record TieredLegacyJournalDraftAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LegacyJournalDraftFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LegacyJournalDraft item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
