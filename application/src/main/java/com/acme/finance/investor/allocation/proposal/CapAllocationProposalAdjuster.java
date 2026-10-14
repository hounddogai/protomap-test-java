package com.acme.finance.investor.allocation.proposal;

public record CapAllocationProposalAdjuster(double cap) implements AllocationProposalAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AllocationProposal item, double value) {
        return Math.min(value, cap);
    }
}
