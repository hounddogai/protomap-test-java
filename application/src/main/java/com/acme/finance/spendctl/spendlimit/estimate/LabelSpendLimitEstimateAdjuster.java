package com.acme.finance.spendctl.spendlimit.estimate;

import java.util.Map;

public record LabelSpendLimitEstimateAdjuster(Map<String, Double> factors) implements SpendLimitEstimateAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(SpendLimitEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
