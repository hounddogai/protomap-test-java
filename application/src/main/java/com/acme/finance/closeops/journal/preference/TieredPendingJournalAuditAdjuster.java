package com.acme.finance.closeops.journal.preference;

import java.util.List;

public record TieredPendingJournalAuditAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PendingJournalAuditFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PendingJournalAudit item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
