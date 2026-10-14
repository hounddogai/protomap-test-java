package com.acme.finance.closeops.reconciliation.threshold;

import java.util.Map;

public record SourceFallbackReconciliationRequestAdjuster(
        Map<String, Double> factors) implements FallbackReconciliationRequestFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(FallbackReconciliationRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
