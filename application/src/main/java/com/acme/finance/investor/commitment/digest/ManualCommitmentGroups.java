package com.acme.finance.investor.commitment.digest;

public final class ManualCommitmentGroups {
    private ManualCommitmentGroups() {}

    /** Starts a manual commitment group in status requested. */
    public static ManualCommitmentGroup newManualCommitmentGroup(String code, String title) {
        return new ManualCommitmentGroup(code, title, false, 0, 0, ManualCommitmentGroupStatus.REQUESTED);
    }
}
