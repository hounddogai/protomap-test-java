package com.acme.finance.closeops.reconciliation.plan;

import java.util.Map;

public record ChannelReconciliationPlanAdjuster(Map<String, Double> factors) implements ReconciliationPlanStep {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(ReconciliationPlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
