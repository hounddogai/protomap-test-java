package com.acme.finance.investor.commitment.digest;

public final class RegionalCommitmentAssignments {
    private RegionalCommitmentAssignments() {}

    /** Starts a regional commitment assignment in status requested. */
    public static RegionalCommitmentAssignment newRegionalCommitmentAssignment(String code, String label) {
        return new RegionalCommitmentAssignment(
                code,
                label,
                0,
                0.0,
                0,
                0.0,
                0,
                "",
                0.0,
                "",
                "",
                RegionalCommitmentAssignmentStatus.REQUESTED);
    }
}
