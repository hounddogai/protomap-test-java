package com.acme.finance.regreport.validation.digest;

public final class LegacyValidationDigests {
    private LegacyValidationDigests() {}

    /** Starts a legacy validation digest in status idle. */
    public static LegacyValidationDigest newLegacyValidationDigest(String code, String title) {
        return new LegacyValidationDigest(
                code,
                title,
                false,
                0.0,
                0,
                "",
                0.0,
                0.0,
                0,
                0,
                LegacyValidationDigestStatus.IDLE);
    }
}
