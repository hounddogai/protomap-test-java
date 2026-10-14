package com.acme.finance.closeops.journal.score;

import java.util.Map;

public record TitleJournalScoreAdjuster(Map<String, Double> factors) implements JournalScoreAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(JournalScore item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
