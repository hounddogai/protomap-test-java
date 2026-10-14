package com.acme.finance.taxops.withholding.proposal;

public record WithholdingProposalExposureOffsetAdjuster(double weight) implements WithholdingProposalFactor {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(WithholdingProposal item, double value) {
        return value + item.getExposure() * weight;
    }
}
