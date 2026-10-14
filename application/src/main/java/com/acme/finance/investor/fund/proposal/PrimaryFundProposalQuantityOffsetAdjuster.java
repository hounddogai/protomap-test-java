package com.acme.finance.investor.fund.proposal;

public record PrimaryFundProposalQuantityOffsetAdjuster(double weight) implements PrimaryFundProposalAdjuster {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(PrimaryFundProposal item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
