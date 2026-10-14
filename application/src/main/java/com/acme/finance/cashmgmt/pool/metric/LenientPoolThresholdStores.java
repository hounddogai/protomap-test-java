package com.acme.finance.cashmgmt.pool.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientPoolThresholdStores {
    private LenientPoolThresholdStores() {}

    public static LenientPoolThresholdStore newMemoryLenientPoolThresholdStore() {
        return new MemoryLenientPoolThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientPoolThresholdStore newCachedLenientPoolThresholdStore(LenientPoolThresholdStore inner, int ttl, Clock clock) {
        return new CachedLenientPoolThresholdStore(
                inner,
                Caches.<LenientPoolThreshold>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LenientPoolThreshold> findLenientPoolThresholds(LenientPoolThresholdStore store, LenientPoolThresholdQuery query) {
        return query.apply(store.list());
    }
}
