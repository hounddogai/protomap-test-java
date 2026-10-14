package com.acme.finance.regreport.validation.validationmapping;

public final class SeasonalValidationDigests {
    private SeasonalValidationDigests() {}

    /** Starts a seasonal validation digest in status idle. */
    public static SeasonalValidationDigest newSeasonalValidationDigest(String code, String name) {
        return new SeasonalValidationDigest(code, name, "", "", 0.0, 0, 0.0, SeasonalValidationDigestStatus.IDLE);
    }
}
