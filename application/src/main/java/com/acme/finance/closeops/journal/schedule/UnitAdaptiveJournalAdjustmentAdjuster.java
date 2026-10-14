package com.acme.finance.closeops.journal.schedule;

import java.util.Map;

public record UnitAdaptiveJournalAdjustmentAdjuster(
        Map<String, Double> factors) implements AdaptiveJournalAdjustmentAdjuster {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(AdaptiveJournalAdjustment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
