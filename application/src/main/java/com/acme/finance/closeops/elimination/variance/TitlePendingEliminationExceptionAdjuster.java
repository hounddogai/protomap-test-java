package com.acme.finance.closeops.elimination.variance;

import java.util.Map;

public record TitlePendingEliminationExceptionAdjuster(
        Map<String, Double> factors) implements PendingEliminationExceptionModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PendingEliminationException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
