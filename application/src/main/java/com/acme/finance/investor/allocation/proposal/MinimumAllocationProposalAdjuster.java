package com.acme.finance.investor.allocation.proposal;

public record MinimumAllocationProposalAdjuster(double minimum) implements AllocationProposalAdjuster {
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
