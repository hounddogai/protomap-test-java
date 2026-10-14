package com.acme.finance.closeops.periodclose.closeallocation;

import java.util.Map;

public record LabelScheduledPeriodCloseRecordAdjuster(
        Map<String, Double> factors) implements ScheduledPeriodCloseRecordStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ScheduledPeriodCloseRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
