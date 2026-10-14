package com.acme.finance.cashmgmt.pool.mapping;

import java.util.HashMap;

public final class PoolExceptions {
    private PoolExceptions() {}

    /** Starts a pool exception in status created. */
    public static PoolException newPoolException(String code, String name) {
        return new PoolException(code, name, new HashMap<>(), "", "", 0.0, PoolExceptionStatus.CREATED);
    }
}
