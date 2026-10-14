package com.acme.finance.fpna.variance.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceEntryStores {
    private VarianceEntryStores() {}

    public static VarianceEntryStore newMemoryVarianceEntryStore() {
        return new MemoryVarianceEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceEntryStore newCachedVarianceEntryStore(VarianceEntryStore inner, int ttl, Clock clock) {
        return new CachedVarianceEntryStore(inner, Caches.<VarianceEntry>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<VarianceEntry> findVarianceEntries(VarianceEntryStore store, VarianceEntryQuery query) {
        return query.apply(store.list());
    }
}
