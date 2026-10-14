package com.acme.finance.investor.commitment.baseline;

public final class CommitmentPreferences {
    private CommitmentPreferences() {}

    /** Starts a commitment preference in status created. */
    public static CommitmentPreference newCommitmentPreference(String code, String title) {
        return new CommitmentPreference(code, title, 0, 0, "", 0, 0, CommitmentPreferenceStatus.CREATED);
    }
}
