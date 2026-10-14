package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPolicyBreachNoticeAdjuster(double step) implements PolicyBreachNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PolicyBreachNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
