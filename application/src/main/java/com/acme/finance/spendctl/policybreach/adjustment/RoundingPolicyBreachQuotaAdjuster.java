package com.acme.finance.spendctl.policybreach.adjustment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPolicyBreachQuotaAdjuster(double step) implements PolicyBreachQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PolicyBreachQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}
