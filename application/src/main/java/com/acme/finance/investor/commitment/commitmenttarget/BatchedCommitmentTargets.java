package com.acme.finance.investor.commitment.commitmenttarget;

public final class BatchedCommitmentTargets {
    private BatchedCommitmentTargets() {}

    /** Starts a batched commitment target in status new. */
    public static BatchedCommitmentTarget newBatchedCommitmentTarget(String code, String title) {
        return new BatchedCommitmentTarget(code, title, "", 0.0, 0, "", BatchedCommitmentTargetStatus.NEW);
    }
}
