package com.acme.finance.investor.commitment.baseline;

public final class GlobalCommitmentWindows {
    private GlobalCommitmentWindows() {}

    /** Starts a global commitment window in status draft. */
    public static GlobalCommitmentWindow newGlobalCommitmentWindow(String code, String title) {
        return new GlobalCommitmentWindow(code, title, 0, "", 0.0, 0, 0, "", "", GlobalCommitmentWindowStatus.DRAFT);
    }
}
