package com.acme.finance.spendctl.spendlimit.milestone;

import java.util.ArrayList;

public final class GlobalSpendLimitDigests {
    private GlobalSpendLimitDigests() {}

    /** Starts a global spend limit digest in status proposed. */
    public static GlobalSpendLimitDigest newGlobalSpendLimitDigest(String code, String title) {
        return new GlobalSpendLimitDigest(
                code,
                title,
                0,
                new ArrayList<>(),
                "",
                0.0,
                false,
                0.0,
                GlobalSpendLimitDigestStatus.PROPOSED);
    }
}
