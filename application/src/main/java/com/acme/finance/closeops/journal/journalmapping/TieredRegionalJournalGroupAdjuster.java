package com.acme.finance.closeops.journal.journalmapping;

import java.util.List;

public record TieredRegionalJournalGroupAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RegionalJournalGroupModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RegionalJournalGroup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
