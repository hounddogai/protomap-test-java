package com.acme.finance.fpna.variance.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultVarianceEntryStores {
    private DefaultVarianceEntryStores() {}

    public static DefaultVarianceEntryStore newMemoryDefaultVarianceEntryStore() {
        return new MemoryDefaultVarianceEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultVarianceEntryStore newCachedDefaultVarianceEntryStore(DefaultVarianceEntryStore inner, int ttl, Clock clock) {
        return new CachedDefaultVarianceEntryStore(
                inner,
                Caches.<DefaultVarianceEntry>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<DefaultVarianceEntry> findDefaultVarianceEntries(DefaultVarianceEntryStore store, DefaultVarianceEntryQuery query) {
        return query.apply(store.list());
    }
}
