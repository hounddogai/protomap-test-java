package com.acme.finance.closeops.elimination.preference;

import java.util.ArrayList;

public final class RollingEliminationDigests {
    private RollingEliminationDigests() {}

    /** Starts a rolling elimination digest in status new. */
    public static RollingEliminationDigest newRollingEliminationDigest(String code, String title) {
        return new RollingEliminationDigest(
                code,
                title,
                0,
                "",
                new ArrayList<>(),
                0,
                0,
                RollingEliminationDigestStatus.NEW);
    }
}
