package com.acme.finance.investor.distribution.proposal;

public record PercentPrimaryDistributionProposalAdjuster(
        double percent) implements PrimaryDistributionProposalModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryDistributionProposal item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
