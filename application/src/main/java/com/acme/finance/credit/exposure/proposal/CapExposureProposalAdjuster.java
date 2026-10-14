package com.acme.finance.credit.exposure.proposal;

public record CapExposureProposalAdjuster(double cap) implements ExposureProposalFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ExposureProposal item, double value) {
        return Math.min(value, cap);
    }
}
