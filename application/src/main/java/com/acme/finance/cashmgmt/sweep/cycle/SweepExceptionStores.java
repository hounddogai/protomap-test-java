package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepExceptionStores {
    private SweepExceptionStores() {}

    public static SweepExceptionStore newMemorySweepExceptionStore() {
        return new MemorySweepExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepExceptionStore newCachedSweepExceptionStore(SweepExceptionStore inner, int ttl, Clock clock) {
        return new CachedSweepExceptionStore(inner, Caches.<SweepException>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<SweepException> findSweepExceptions(SweepExceptionStore store, SweepExceptionQuery query) {
        return query.apply(store.list());
    }
}
