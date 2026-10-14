package com.acme.finance.leasing.renewal.proposal;

public record CapBatchedRenewalProposalAdjuster(double cap) implements BatchedRenewalProposalAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedRenewalProposal item, double value) {
        return Math.min(value, cap);
    }
}
