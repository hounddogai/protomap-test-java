package com.acme.finance.revrec.schedule.summary;

import java.util.Map;

public record RegionScheduleSummaryAdjuster(Map<String, Double> factors) implements ScheduleSummaryModifier {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(ScheduleSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
