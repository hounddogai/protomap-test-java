package com.acme.finance.closeops.journal.quota;

import java.util.List;

public record TieredJournalQuotaAdjuster(List<Double> bounds, List<Double> rates) implements JournalQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(JournalQuota item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
