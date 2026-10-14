package com.acme.finance.regreport.validation.policy;

public final class TieredValidationSegments {
    private TieredValidationSegments() {}

    /** Starts a tiered validation segment in status proposed. */
    public static TieredValidationSegment newTieredValidationSegment(String code, String name) {
        return new TieredValidationSegment(
                code,
                name,
                0.0,
                0.0,
                0.0,
                false,
                0,
                0,
                0.0,
                false,
                TieredValidationSegmentStatus.PROPOSED);
    }
}
