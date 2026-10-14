package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CapitalCallCheckpointStores {
    private CapitalCallCheckpointStores() {}

    public static CapitalCallCheckpointStore newMemoryCapitalCallCheckpointStore() {
        return new MemoryCapitalCallCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static CapitalCallCheckpointStore newCachedCapitalCallCheckpointStore(CapitalCallCheckpointStore inner, int ttl, Clock clock) {
        return new CachedCapitalCallCheckpointStore(
                inner,
                Caches.<CapitalCallCheckpoint>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<CapitalCallCheckpoint> findCapitalCallCheckpoints(CapitalCallCheckpointStore store, CapitalCallCheckpointQuery query) {
        return query.apply(store.list());
    }
}
