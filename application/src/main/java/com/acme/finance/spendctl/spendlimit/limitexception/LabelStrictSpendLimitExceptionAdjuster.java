package com.acme.finance.spendctl.spendlimit.limitexception;

import java.util.Map;

public record LabelStrictSpendLimitExceptionAdjuster(
        Map<String, Double> factors) implements StrictSpendLimitExceptionStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(StrictSpendLimitException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
