package com.acme.finance.investor.distribution.proposal;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingDistributionRuleAdjuster(double step) implements PendingDistributionRuleStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingDistributionRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
