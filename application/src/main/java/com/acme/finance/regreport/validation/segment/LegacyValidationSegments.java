package com.acme.finance.regreport.validation.segment;

public final class LegacyValidationSegments {
    private LegacyValidationSegments() {}

    /** Starts a legacy validation segment in status proposed. */
    public static LegacyValidationSegment newLegacyValidationSegment(String code, String name) {
        return new LegacyValidationSegment(code, name, 0.0, 0.0, 0, LegacyValidationSegmentStatus.PROPOSED);
    }
}
