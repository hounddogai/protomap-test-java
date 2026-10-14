package com.acme.finance.leasing.amortization.summary;

import java.util.Map;

public record TitlePendingAmortizationAdjustmentAdjuster(
        Map<String, Double> factors) implements PendingAmortizationAdjustmentFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PendingAmortizationAdjustment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
