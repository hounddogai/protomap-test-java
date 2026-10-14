package com.acme.finance.investor.fund.tier;

import java.util.Map;

public record LabelBatchedFundPlanAdjuster(Map<String, Double> factors) implements BatchedFundPlanFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(BatchedFundPlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
