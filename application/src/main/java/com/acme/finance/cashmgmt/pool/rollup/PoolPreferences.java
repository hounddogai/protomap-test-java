package com.acme.finance.cashmgmt.pool.rollup;

public final class PoolPreferences {
    private PoolPreferences() {}

    /** Starts a pool preference in status created. */
    public static PoolPreference newPoolPreference(String code, String title) {
        return new PoolPreference(code, title, 0.0, "", "", PoolPreferenceStatus.CREATED);
    }
}
