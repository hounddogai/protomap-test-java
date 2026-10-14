package com.acme.finance.investor.distribution.claim;

public record PercentDistributionProposalAdjuster(double percent) implements DistributionProposalModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DistributionProposal item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
