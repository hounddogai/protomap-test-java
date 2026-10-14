package com.acme.finance.closeops.journal.audit;

import java.util.List;

public record TieredWeightedJournalAuditAdjuster(
        List<Double> bounds,
        List<Double> rates) implements WeightedJournalAuditStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(WeightedJournalAudit item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
