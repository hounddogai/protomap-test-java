package com.acme.finance.closeops.journal.forecast;

import java.util.Map;

public record TitleDefaultJournalBundleAdjuster(Map<String, Double> factors) implements DefaultJournalBundleAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(DefaultJournalBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
