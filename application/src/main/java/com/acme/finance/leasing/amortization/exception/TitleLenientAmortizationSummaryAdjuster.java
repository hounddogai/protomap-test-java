package com.acme.finance.leasing.amortization.exception;

import java.util.Map;

public record TitleLenientAmortizationSummaryAdjuster(
        Map<String, Double> factors) implements LenientAmortizationSummaryStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(LenientAmortizationSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
