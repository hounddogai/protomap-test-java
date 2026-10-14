package com.acme.finance.closeops.journal.target;

import java.util.Map;

public record SourceSeasonalJournalBundleAdjuster(
        Map<String, Double> factors) implements SeasonalJournalBundleAdjuster {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(SeasonalJournalBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
