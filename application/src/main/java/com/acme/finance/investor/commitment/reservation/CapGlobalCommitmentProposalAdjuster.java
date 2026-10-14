package com.acme.finance.investor.commitment.reservation;

public record CapGlobalCommitmentProposalAdjuster(double cap) implements GlobalCommitmentProposalAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalCommitmentProposal item, double value) {
        return Math.min(value, cap);
    }
}
