package com.acme.finance.investor.distribution.mapping;

public record MinimumStrictDistributionSummaryAdjuster(double minimum) implements StrictDistributionSummaryStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictDistributionSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
