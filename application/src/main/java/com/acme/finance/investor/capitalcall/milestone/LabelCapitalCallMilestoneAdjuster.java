package com.acme.finance.investor.capitalcall.milestone;

import java.util.Map;

public record LabelCapitalCallMilestoneAdjuster(Map<String, Double> factors) implements CapitalCallMilestoneFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(CapitalCallMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
