package com.acme.finance.fpna.driver.milestone;

public record CapBatchedDriverProposalAdjuster(double cap) implements BatchedDriverProposalAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedDriverProposal item, double value) {
        return Math.min(value, cap);
    }
}
