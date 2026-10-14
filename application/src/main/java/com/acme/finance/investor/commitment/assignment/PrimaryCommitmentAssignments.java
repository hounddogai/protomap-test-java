package com.acme.finance.investor.commitment.assignment;

public final class PrimaryCommitmentAssignments {
    private PrimaryCommitmentAssignments() {}

    /** Starts a primary commitment assignment in status idle. */
    public static PrimaryCommitmentAssignment newPrimaryCommitmentAssignment(String code, String label) {
        return new PrimaryCommitmentAssignment(
                code,
                label,
                "",
                "",
                0,
                "",
                0,
                0.0,
                "",
                false,
                0,
                PrimaryCommitmentAssignmentStatus.IDLE);
    }
}
