package com.acme.finance.leasing.amortization.amortizationoverride;

import java.util.Map;

public record CategoryAmortizationSummaryAdjuster(Map<String, Double> factors) implements AmortizationSummaryStep {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(AmortizationSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
