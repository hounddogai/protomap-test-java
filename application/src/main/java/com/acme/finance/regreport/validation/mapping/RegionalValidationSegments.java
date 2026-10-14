package com.acme.finance.regreport.validation.mapping;

public final class RegionalValidationSegments {
    private RegionalValidationSegments() {}

    /** Starts a regional validation segment in status draft. */
    public static RegionalValidationSegment newRegionalValidationSegment(String code, String name) {
        return new RegionalValidationSegment(
                code,
                name,
                "",
                "",
                0.0,
                0.0,
                "",
                "",
                RegionalValidationSegmentStatus.DRAFT);
    }
}
