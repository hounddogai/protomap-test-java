package com.acme.finance.taxops.taxreturn.plan;

import java.util.Map;

public record TitlePendingTaxReturnRecordAdjuster(Map<String, Double> factors) implements PendingTaxReturnRecordStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PendingTaxReturnRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
