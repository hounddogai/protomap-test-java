package com.acme.finance.closeops.elimination.eliminationdraft;

public final class StrictEliminationSegments {
    private StrictEliminationSegments() {}

    /** Starts a strict elimination segment in status requested. */
    public static StrictEliminationSegment newStrictEliminationSegment(String code, String title) {
        return new StrictEliminationSegment(
                code,
                title,
                0.0,
                0,
                "",
                false,
                0.0,
                0,
                0,
                StrictEliminationSegmentStatus.REQUESTED);
    }
}
