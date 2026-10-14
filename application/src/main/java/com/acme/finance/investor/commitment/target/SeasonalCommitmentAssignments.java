package com.acme.finance.investor.commitment.target;

public final class SeasonalCommitmentAssignments {
    private SeasonalCommitmentAssignments() {}

    /** Starts a seasonal commitment assignment in status new. */
    public static SeasonalCommitmentAssignment newSeasonalCommitmentAssignment(String code, String title) {
        return new SeasonalCommitmentAssignment(code, title, "", 0.0, "", SeasonalCommitmentAssignmentStatus.NEW);
    }
}
