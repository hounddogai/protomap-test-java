package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepBaselineStores {
    private SweepBaselineStores() {}

    public static SweepBaselineStore newMemorySweepBaselineStore() {
        return new MemorySweepBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepBaselineStore newCachedSweepBaselineStore(SweepBaselineStore inner, int ttl, Clock clock) {
        return new CachedSweepBaselineStore(inner, Caches.<SweepBaseline>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<SweepBaseline> findSweepBaselines(SweepBaselineStore store, SweepBaselineQuery query) {
        return query.apply(store.list());
    }
}
