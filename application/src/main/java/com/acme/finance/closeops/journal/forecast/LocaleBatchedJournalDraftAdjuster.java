package com.acme.finance.closeops.journal.forecast;

import java.util.Map;

public record LocaleBatchedJournalDraftAdjuster(Map<String, Double> factors) implements BatchedJournalDraftModifier {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(BatchedJournalDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
