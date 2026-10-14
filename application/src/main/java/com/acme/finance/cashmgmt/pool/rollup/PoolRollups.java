package com.acme.finance.cashmgmt.pool.rollup;

import java.util.HashMap;

public final class PoolRollups {
    private PoolRollups() {}

    /** Starts a pool rollup in status new. */
    public static PoolRollup newPoolRollup(String code, String name) {
        return new PoolRollup(code, name, 0, 0.0, new HashMap<>(), PoolRollupStatus.NEW);
    }
}
