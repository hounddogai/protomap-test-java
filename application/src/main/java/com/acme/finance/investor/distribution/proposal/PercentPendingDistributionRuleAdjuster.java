package com.acme.finance.investor.distribution.proposal;

public record PercentPendingDistributionRuleAdjuster(double percent) implements PendingDistributionRuleStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingDistributionRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
