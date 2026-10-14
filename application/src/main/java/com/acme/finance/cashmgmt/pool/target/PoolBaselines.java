package com.acme.finance.cashmgmt.pool.target;

import java.util.ArrayList;

public final class PoolBaselines {
    private PoolBaselines() {}

    /** Starts a pool baseline in status proposed. */
    public static PoolBaseline newPoolBaseline(String code, String label) {
        return new PoolBaseline(code, label, "", 0, 0.0, new ArrayList<>(), PoolBaselineStatus.PROPOSED);
    }
}
