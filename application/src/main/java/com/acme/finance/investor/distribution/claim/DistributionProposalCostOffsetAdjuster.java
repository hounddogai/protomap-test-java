package com.acme.finance.investor.distribution.claim;

public record DistributionProposalCostOffsetAdjuster(double weight) implements DistributionProposalModifier {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(DistributionProposal item, double value) {
        return value + item.getCost() * weight;
    }
}
