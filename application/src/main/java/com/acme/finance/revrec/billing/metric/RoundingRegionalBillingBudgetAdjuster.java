package com.acme.finance.revrec.billing.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalBillingBudgetAdjuster(double step) implements RegionalBillingBudgetStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalBillingBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
