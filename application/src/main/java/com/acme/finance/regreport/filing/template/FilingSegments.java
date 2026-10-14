package com.acme.finance.regreport.filing.template;

public final class FilingSegments {
    private FilingSegments() {}

    /** Starts a filing segment in status new. */
    public static FilingSegment newFilingSegment(String code, String label) {
        return new FilingSegment(code, label, "", 0, 0.0, "", "", false, "", "", "", FilingSegmentStatus.NEW);
    }
}
