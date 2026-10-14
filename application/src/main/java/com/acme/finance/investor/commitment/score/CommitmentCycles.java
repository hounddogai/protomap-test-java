package com.acme.finance.investor.commitment.score;

public final class CommitmentCycles {
    private CommitmentCycles() {}

    /** Starts a commitment cycle in status new. */
    public static CommitmentCycle newCommitmentCycle(String code, String title) {
        return new CommitmentCycle(code, title, 0.0, "", "", 0, CommitmentCycleStatus.NEW);
    }
}
