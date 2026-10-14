package com.acme.finance.taxops.nexus.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusSummaryStores {
    private NexusSummaryStores() {}

    public static NexusSummaryStore newMemoryNexusSummaryStore() {
        return new MemoryNexusSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusSummaryStore newCachedNexusSummaryStore(NexusSummaryStore inner, int ttl, Clock clock) {
        return new CachedNexusSummaryStore(inner, Caches.<NexusSummary>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<NexusSummary> findNexusSummaries(NexusSummaryStore store, NexusSummaryQuery query) {
        return query.apply(store.list());
    }
}
