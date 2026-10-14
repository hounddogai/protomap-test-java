package com.acme.finance.investor.distribution.proposal;

public record PendingDistributionRuleInterestRateOffsetAdjuster(double weight) implements PendingDistributionRuleStep {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(PendingDistributionRule item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
