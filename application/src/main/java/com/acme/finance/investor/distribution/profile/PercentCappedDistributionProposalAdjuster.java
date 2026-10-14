package com.acme.finance.investor.distribution.profile;

public record PercentCappedDistributionProposalAdjuster(double percent) implements CappedDistributionProposalAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedDistributionProposal item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
