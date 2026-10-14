package com.acme.finance.fpna.allocation.slot;

public record MinimumAllocationProposalAdjuster(double minimum) implements AllocationProposalModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AllocationProposal item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
