package com.acme.finance.credit.rating.cycle;

import java.util.Map;

public record CategoryScheduledRatingSummaryAdjuster(
        Map<String, Double> factors) implements ScheduledRatingSummaryStep {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(ScheduledRatingSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
