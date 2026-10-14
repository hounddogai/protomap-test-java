package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.Map;

public record TitleAmortizationBatchAdjuster(Map<String, Double> factors) implements AmortizationBatchAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(AmortizationBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
