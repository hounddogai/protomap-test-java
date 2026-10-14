package com.acme.finance.taxops.nexus.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusBaselineStores {
    private NexusBaselineStores() {}

    public static NexusBaselineStore newMemoryNexusBaselineStore() {
        return new MemoryNexusBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusBaselineStore newCachedNexusBaselineStore(NexusBaselineStore inner, int ttl, Clock clock) {
        return new CachedNexusBaselineStore(inner, Caches.<NexusBaseline>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<NexusBaseline> findNexusBaselines(NexusBaselineStore store, NexusBaselineQuery query) {
        return query.apply(store.list());
    }
}
