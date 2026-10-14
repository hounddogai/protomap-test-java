package com.acme.finance.regreport.validation.policy;

public final class ValidationSegments {
    private ValidationSegments() {}

    /** Starts a validation segment in status draft. */
    public static ValidationSegment newValidationSegment(String code, String title) {
        return new ValidationSegment(code, title, 0.0, "", 0.0, false, 0, "", 0.0, 0, 0, ValidationSegmentStatus.DRAFT);
    }
}
