package com.acme.finance.closeops.journal.reservation;

import java.util.List;

public record TieredRegionalJournalDraftAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RegionalJournalDraftStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RegionalJournalDraft item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
