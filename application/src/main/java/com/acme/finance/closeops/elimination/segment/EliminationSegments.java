package com.acme.finance.closeops.elimination.segment;

public final class EliminationSegments {
    private EliminationSegments() {}

    /** Starts a elimination segment in status proposed. */
    public static EliminationSegment newEliminationSegment(String code, String title) {
        return new EliminationSegment(code, title, 0, "", "", 0.0, 0, "", EliminationSegmentStatus.PROPOSED);
    }
}
