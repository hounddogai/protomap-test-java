package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryStatutoryReturnBatchStores {
    private PrimaryStatutoryReturnBatchStores() {}

    public static PrimaryStatutoryReturnBatchStore newMemoryPrimaryStatutoryReturnBatchStore() {
        return new MemoryPrimaryStatutoryReturnBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryStatutoryReturnBatchStore newCachedPrimaryStatutoryReturnBatchStore(PrimaryStatutoryReturnBatchStore inner, int ttl, Clock clock) {
        return new CachedPrimaryStatutoryReturnBatchStore(
                inner,
                Caches.<PrimaryStatutoryReturnBatch>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryStatutoryReturnBatch> findPrimaryStatutoryReturnBatches(PrimaryStatutoryReturnBatchStore store, PrimaryStatutoryReturnBatchQuery query) {
        return query.apply(store.list());
    }
}
