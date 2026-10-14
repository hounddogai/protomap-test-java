package com.acme.finance.investor.capitalcall.primarycallestimate;

import java.util.Map;

public record LabelRollingCapitalCallEstimateAdjuster(
        Map<String, Double> factors) implements RollingCapitalCallEstimateStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(RollingCapitalCallEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
