package com.acme.finance.closeops.journal.batch;

import java.util.Map;

public record TitleJournalBatchAdjuster(Map<String, Double> factors) implements JournalBatchAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(JournalBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
