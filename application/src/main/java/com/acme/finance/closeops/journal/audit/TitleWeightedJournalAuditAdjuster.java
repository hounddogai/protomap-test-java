package com.acme.finance.closeops.journal.audit;

import java.util.Map;

public record TitleWeightedJournalAuditAdjuster(Map<String, Double> factors) implements WeightedJournalAuditStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(WeightedJournalAudit item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
