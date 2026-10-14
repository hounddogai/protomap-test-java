package com.acme.finance.investor.commitment.cycle;

public final class CommitmentSegments {
    private CommitmentSegments() {}

    /** Starts a commitment segment in status requested. */
    public static CommitmentSegment newCommitmentSegment(String code, String label) {
        return new CommitmentSegment(code, label, 0, 0.0, 0.0, 0, "", "", 0.0, 0, CommitmentSegmentStatus.REQUESTED);
    }
}
