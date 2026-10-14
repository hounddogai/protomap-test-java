package com.acme.finance.kit.cache;

import com.acme.finance.kit.clock.Clock;

public final class Caches {
    private Caches() {}

    public static <V> TtlCache<V> newTtlCache(int capacity, int ttl, Clock clock) {
        return new TtlCache<>(capacity, ttl, clock);
    }
}
