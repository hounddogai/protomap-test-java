package com.acme.finance.leasing.amortization.draft;

import java.util.Map;

public record TitleAmortizationDraftAdjuster(Map<String, Double> factors) implements AmortizationDraftStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(AmortizationDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
