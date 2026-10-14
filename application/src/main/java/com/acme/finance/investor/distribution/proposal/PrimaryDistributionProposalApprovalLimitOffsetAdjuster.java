package com.acme.finance.investor.distribution.proposal;

public record PrimaryDistributionProposalApprovalLimitOffsetAdjuster(
        double weight) implements PrimaryDistributionProposalModifier {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(PrimaryDistributionProposal item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
