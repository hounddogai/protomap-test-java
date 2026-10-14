package com.acme.finance.closeops.reconciliation.adjustment;

import java.util.Map;

public record SourceReconciliationForecastAdjuster(
        Map<String, Double> factors) implements ReconciliationForecastModifier {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(ReconciliationForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
