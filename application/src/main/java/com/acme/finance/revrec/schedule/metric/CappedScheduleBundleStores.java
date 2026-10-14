package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedScheduleBundleStores {
    private CappedScheduleBundleStores() {}

    public static CappedScheduleBundleStore newMemoryCappedScheduleBundleStore() {
        return new MemoryCappedScheduleBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedScheduleBundleStore newCachedCappedScheduleBundleStore(CappedScheduleBundleStore inner, int ttl, Clock clock) {
        return new CachedCappedScheduleBundleStore(
                inner,
                Caches.<CappedScheduleBundle>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<CappedScheduleBundle> findCappedScheduleBundles(CappedScheduleBundleStore store, CappedScheduleBundleQuery query) {
        return query.apply(store.list());
    }
}
