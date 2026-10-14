package com.acme.finance.investor.commitment.allocation;

public record PercentCommitmentAllocationAdjuster(double percent) implements CommitmentAllocationFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CommitmentAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
