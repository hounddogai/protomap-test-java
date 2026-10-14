package com.acme.finance.fpna.allocation.slot;

public record CapAllocationProposalAdjuster(double cap) implements AllocationProposalModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AllocationProposal item, double value) {
        return Math.min(value, cap);
    }
}
