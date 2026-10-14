package com.acme.finance.spendctl.spendlimit.digest;

public final class PrimarySpendLimitDigests {
    private PrimarySpendLimitDigests() {}

    /** Starts a primary spend limit digest in status proposed. */
    public static PrimarySpendLimitDigest newPrimarySpendLimitDigest(String code, String name) {
        return new PrimarySpendLimitDigest(code, name, "", false, 0.0, 0, 0.0, PrimarySpendLimitDigestStatus.PROPOSED);
    }
}
