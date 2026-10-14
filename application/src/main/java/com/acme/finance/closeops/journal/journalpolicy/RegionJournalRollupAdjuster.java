package com.acme.finance.closeops.journal.journalpolicy;

import java.util.Map;

public record RegionJournalRollupAdjuster(Map<String, Double> factors) implements JournalRollupModifier {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(JournalRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
