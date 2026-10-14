package com.acme.finance.fpna.allocation.slot;

public record PercentAllocationProposalAdjuster(double percent) implements AllocationProposalModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AllocationProposal item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
