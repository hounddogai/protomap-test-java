package com.acme.finance.spendctl.receipt.plan;

import java.util.Map;

public record TitleSeasonalReceiptPlanAdjuster(Map<String, Double> factors) implements SeasonalReceiptPlanAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(SeasonalReceiptPlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
