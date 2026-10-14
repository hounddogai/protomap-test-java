package com.acme.finance.spendctl.spendlimit.target;

public final class SpendLimitDigests {
    private SpendLimitDigests() {}

    /** Starts a spend limit digest in status draft. */
    public static SpendLimitDigest newSpendLimitDigest(String code, String name) {
        return new SpendLimitDigest(code, name, 0.0, false, 0.0, 0, false, 0, "", 0.0, 0, SpendLimitDigestStatus.DRAFT);
    }
}
