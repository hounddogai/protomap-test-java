package com.acme.finance.investor.commitment.proposal;

public final class PendingCommitmentWindows {
    private PendingCommitmentWindows() {}

    /** Starts a pending commitment window in status draft. */
    public static PendingCommitmentWindow newPendingCommitmentWindow(String code, String label) {
        return new PendingCommitmentWindow(
                code,
                label,
                0.0,
                0.0,
                0,
                "",
                0,
                false,
                0.0,
                "",
                PendingCommitmentWindowStatus.DRAFT);
    }
}
