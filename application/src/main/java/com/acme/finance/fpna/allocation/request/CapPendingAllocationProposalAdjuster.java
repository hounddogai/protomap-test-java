package com.acme.finance.fpna.allocation.request;

public record CapPendingAllocationProposalAdjuster(double cap) implements PendingAllocationProposalAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingAllocationProposal item, double value) {
        return Math.min(value, cap);
    }
}
