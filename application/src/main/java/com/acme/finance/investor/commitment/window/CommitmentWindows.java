package com.acme.finance.investor.commitment.window;

public final class CommitmentWindows {
    private CommitmentWindows() {}

    /** Starts a commitment window in status new. */
    public static CommitmentWindow newCommitmentWindow(String code, String name) {
        return new CommitmentWindow(code, name, "", 0.0, false, "", 0, CommitmentWindowStatus.NEW);
    }
}
