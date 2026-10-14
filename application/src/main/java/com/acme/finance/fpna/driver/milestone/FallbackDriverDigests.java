package com.acme.finance.fpna.driver.milestone;

public final class FallbackDriverDigests {
    private FallbackDriverDigests() {}

    /** Starts a fallback driver digest in status requested. */
    public static FallbackDriverDigest newFallbackDriverDigest(String code, String name) {
        return new FallbackDriverDigest(
                code,
                name,
                0,
                0.0,
                "",
                "",
                "",
                0.0,
                0.0,
                0.0,
                "",
                FallbackDriverDigestStatus.REQUESTED);
    }
}
