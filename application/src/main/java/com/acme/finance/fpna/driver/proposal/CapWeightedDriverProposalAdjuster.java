package com.acme.finance.fpna.driver.proposal;

public record CapWeightedDriverProposalAdjuster(double cap) implements WeightedDriverProposalFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedDriverProposal item, double value) {
        return Math.min(value, cap);
    }
}
