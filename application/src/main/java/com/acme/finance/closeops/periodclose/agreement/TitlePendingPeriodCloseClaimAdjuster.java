package com.acme.finance.closeops.periodclose.agreement;

import java.util.Map;

public record TitlePendingPeriodCloseClaimAdjuster(Map<String, Double> factors) implements PendingPeriodCloseClaimStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PendingPeriodCloseClaim item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
