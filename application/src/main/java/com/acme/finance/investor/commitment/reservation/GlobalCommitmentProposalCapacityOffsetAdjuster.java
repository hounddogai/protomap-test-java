package com.acme.finance.investor.commitment.reservation;

public record GlobalCommitmentProposalCapacityOffsetAdjuster(
        double weight) implements GlobalCommitmentProposalAdjuster {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(GlobalCommitmentProposal item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
