package com.acme.finance.investor.distribution.mapping;

public record CapStrictDistributionSummaryAdjuster(double cap) implements StrictDistributionSummaryStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictDistributionSummary item, double value) {
        return Math.min(value, cap);
    }
}
