package com.acme.finance.cashmgmt.sweep.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepAdjustmentStores {
    private SweepAdjustmentStores() {}

    public static SweepAdjustmentStore newMemorySweepAdjustmentStore() {
        return new MemorySweepAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepAdjustmentStore newCachedSweepAdjustmentStore(SweepAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedSweepAdjustmentStore(inner, Caches.<SweepAdjustment>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<SweepAdjustment> findSweepAdjustments(SweepAdjustmentStore store, SweepAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
