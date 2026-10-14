package com.acme.finance.investor.commitment.allocation;

public record MinimumCommitmentAllocationAdjuster(double minimum) implements CommitmentAllocationFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CommitmentAllocation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
