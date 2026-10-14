package com.acme.finance.credit.creditline.proposal;

public record RollingCreditLineProposalVersionOffsetAdjuster(double weight) implements RollingCreditLineProposalFactor {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(RollingCreditLineProposal item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
