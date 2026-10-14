package com.acme.finance.revrec.billing.window;

import java.util.Map;

public record LocaleBatchedBillingCheckpointAdjuster(
        Map<String, Double> factors) implements BatchedBillingCheckpointAdjuster {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(BatchedBillingCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
