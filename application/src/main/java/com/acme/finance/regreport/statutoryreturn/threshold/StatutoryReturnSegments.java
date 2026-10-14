package com.acme.finance.regreport.statutoryreturn.threshold;

public final class StatutoryReturnSegments {
    private StatutoryReturnSegments() {}

    /** Starts a statutory return segment in status requested. */
    public static StatutoryReturnSegment newStatutoryReturnSegment(String code, String title) {
        return new StatutoryReturnSegment(code, title, 0, "", 0, StatutoryReturnSegmentStatus.REQUESTED);
    }
}
