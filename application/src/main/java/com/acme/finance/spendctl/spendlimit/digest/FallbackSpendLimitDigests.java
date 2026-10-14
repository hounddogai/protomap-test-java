package com.acme.finance.spendctl.spendlimit.digest;

public final class FallbackSpendLimitDigests {
    private FallbackSpendLimitDigests() {}

    /** Starts a fallback spend limit digest in status requested. */
    public static FallbackSpendLimitDigest newFallbackSpendLimitDigest(String code, String name) {
        return new FallbackSpendLimitDigest(
                code,
                name,
                0.0,
                0.0,
                "",
                "",
                0,
                "",
                0.0,
                FallbackSpendLimitDigestStatus.REQUESTED);
    }
}
