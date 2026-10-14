package com.acme.finance.closeops.journal.target;

import java.util.Map;

public record TitleSeasonalJournalDraftAdjuster(Map<String, Double> factors) implements SeasonalJournalDraftFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(SeasonalJournalDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
