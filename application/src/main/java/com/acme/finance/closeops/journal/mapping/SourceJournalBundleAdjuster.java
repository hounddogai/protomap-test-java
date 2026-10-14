package com.acme.finance.closeops.journal.mapping;

import java.util.Map;

public record SourceJournalBundleAdjuster(Map<String, Double> factors) implements JournalBundleFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(JournalBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
