package com.acme.finance.cashmgmt.pool.claim;

public final class RollingPoolDigests {
    private RollingPoolDigests() {}

    /** Starts a rolling pool digest in status open. */
    public static RollingPoolDigest newRollingPoolDigest(String code, String label) {
        return new RollingPoolDigest(code, label, false, 0.0, 0, RollingPoolDigestStatus.OPEN);
    }
}
