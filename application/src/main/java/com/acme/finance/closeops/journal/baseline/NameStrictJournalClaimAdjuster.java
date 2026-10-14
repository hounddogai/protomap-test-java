package com.acme.finance.closeops.journal.baseline;

import java.util.Map;

public record NameStrictJournalClaimAdjuster(Map<String, Double> factors) implements StrictJournalClaimAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(StrictJournalClaim item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
