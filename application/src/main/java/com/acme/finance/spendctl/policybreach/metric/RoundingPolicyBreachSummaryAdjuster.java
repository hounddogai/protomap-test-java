package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPolicyBreachSummaryAdjuster(double step) implements PolicyBreachSummaryFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PolicyBreachSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
