package com.acme.finance.taxops.taxreturn.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnCheckpointStores {
    private TaxReturnCheckpointStores() {}

    public static TaxReturnCheckpointStore newMemoryTaxReturnCheckpointStore() {
        return new MemoryTaxReturnCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnCheckpointStore newCachedTaxReturnCheckpointStore(TaxReturnCheckpointStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnCheckpointStore(
                inner,
                Caches.<TaxReturnCheckpoint>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<TaxReturnCheckpoint> findTaxReturnCheckpoints(TaxReturnCheckpointStore store, TaxReturnCheckpointQuery query) {
        return query.apply(store.list());
    }
}
