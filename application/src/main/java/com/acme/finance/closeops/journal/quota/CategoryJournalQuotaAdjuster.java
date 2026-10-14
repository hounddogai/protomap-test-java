package com.acme.finance.closeops.journal.quota;

import java.util.Map;

public record CategoryJournalQuotaAdjuster(Map<String, Double> factors) implements JournalQuotaAdjuster {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(JournalQuota item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
