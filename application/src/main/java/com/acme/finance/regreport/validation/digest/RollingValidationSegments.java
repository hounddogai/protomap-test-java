package com.acme.finance.regreport.validation.digest;

public final class RollingValidationSegments {
    private RollingValidationSegments() {}

    /** Starts a rolling validation segment in status draft. */
    public static RollingValidationSegment newRollingValidationSegment(String code, String label) {
        return new RollingValidationSegment(code, label, 0, 0.0, "", RollingValidationSegmentStatus.DRAFT);
    }
}
