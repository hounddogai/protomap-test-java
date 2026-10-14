package com.acme.finance.closeops.journal.score;

import java.util.Map;

public record UnitJournalThresholdAdjuster(Map<String, Double> factors) implements JournalThresholdAdjuster {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(JournalThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
