package com.acme.finance.closeops.elimination.quota;

public final class EliminationDigests {
    private EliminationDigests() {}

    /** Starts a elimination digest in status draft. */
    public static EliminationDigest newEliminationDigest(String code, String name) {
        return new EliminationDigest(code, name, 0, 0.0, "", "", 0.0, 0, false, 0.0, 0, EliminationDigestStatus.DRAFT);
    }
}
