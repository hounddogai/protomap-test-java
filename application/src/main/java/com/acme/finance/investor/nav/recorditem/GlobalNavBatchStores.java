package com.acme.finance.investor.nav.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalNavBatchStores {
    private GlobalNavBatchStores() {}

    public static GlobalNavBatchStore newMemoryGlobalNavBatchStore() {
        return new MemoryGlobalNavBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalNavBatchStore newCachedGlobalNavBatchStore(GlobalNavBatchStore inner, int ttl, Clock clock) {
        return new CachedGlobalNavBatchStore(inner, Caches.<GlobalNavBatch>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<GlobalNavBatch> findGlobalNavBatches(GlobalNavBatchStore store, GlobalNavBatchQuery query) {
        return query.apply(store.list());
    }
}
