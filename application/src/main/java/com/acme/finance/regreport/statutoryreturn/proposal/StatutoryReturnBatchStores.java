package com.acme.finance.regreport.statutoryreturn.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnBatchStores {
    private StatutoryReturnBatchStores() {}

    public static StatutoryReturnBatchStore newMemoryStatutoryReturnBatchStore() {
        return new MemoryStatutoryReturnBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnBatchStore newCachedStatutoryReturnBatchStore(StatutoryReturnBatchStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnBatchStore(
                inner,
                Caches.<StatutoryReturnBatch>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnBatch> findStatutoryReturnBatches(StatutoryReturnBatchStore store, StatutoryReturnBatchQuery query) {
        return query.apply(store.list());
    }
}
