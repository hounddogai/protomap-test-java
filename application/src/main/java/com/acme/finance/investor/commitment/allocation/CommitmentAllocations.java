package com.acme.finance.investor.commitment.allocation;

public final class CommitmentAllocations {
    private CommitmentAllocations() {}

    /** Starts a commitment allocation in status idle. */
    public static CommitmentAllocation newCommitmentAllocation(String code, String label) {
        return new CommitmentAllocation(code, label, 0.0, "", 0.0, false, CommitmentAllocationStatus.IDLE);
    }
}
