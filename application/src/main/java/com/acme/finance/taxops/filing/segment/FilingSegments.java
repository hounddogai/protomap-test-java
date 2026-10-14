package com.acme.finance.taxops.filing.segment;

public final class FilingSegments {
    private FilingSegments() {}

    /** Starts a filing segment in status new. */
    public static FilingSegment newFilingSegment(String code, String title) {
        return new FilingSegment(code, title, "", "", 0.0, "", 0, 0, 0, 0, FilingSegmentStatus.NEW);
    }
}
