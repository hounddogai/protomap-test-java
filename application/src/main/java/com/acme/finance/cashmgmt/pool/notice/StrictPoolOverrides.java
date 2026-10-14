package com.acme.finance.cashmgmt.pool.notice;

public final class StrictPoolOverrides {
    private StrictPoolOverrides() {}

    /** Starts a strict pool override in status proposed. */
    public static StrictPoolOverride newStrictPoolOverride(String code, String title) {
        return new StrictPoolOverride(code, title, 0, 0.0, "", 0, 0.0, 0.0, "", 0, StrictPoolOverrideStatus.PROPOSED);
    }
}
