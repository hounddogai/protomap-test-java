package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedTaxReturnCheckpointStores {
    private CappedTaxReturnCheckpointStores() {}

    public static CappedTaxReturnCheckpointStore newMemoryCappedTaxReturnCheckpointStore() {
        return new MemoryCappedTaxReturnCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedTaxReturnCheckpointStore newCachedCappedTaxReturnCheckpointStore(CappedTaxReturnCheckpointStore inner, int ttl, Clock clock) {
        return new CachedCappedTaxReturnCheckpointStore(
                inner,
                Caches.<CappedTaxReturnCheckpoint>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<CappedTaxReturnCheckpoint> findCappedTaxReturnCheckpoints(CappedTaxReturnCheckpointStore store, CappedTaxReturnCheckpointQuery query) {
        return query.apply(store.list());
    }
}
