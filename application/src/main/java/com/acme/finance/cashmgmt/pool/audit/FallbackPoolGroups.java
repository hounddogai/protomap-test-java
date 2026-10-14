package com.acme.finance.cashmgmt.pool.audit;

public final class FallbackPoolGroups {
    private FallbackPoolGroups() {}

    /** Starts a fallback pool group in status draft. */
    public static FallbackPoolGroup newFallbackPoolGroup(String code, String label) {
        return new FallbackPoolGroup(code, label, 0, "", "", 0.0, 0.0, 0.0, FallbackPoolGroupStatus.DRAFT);
    }
}
