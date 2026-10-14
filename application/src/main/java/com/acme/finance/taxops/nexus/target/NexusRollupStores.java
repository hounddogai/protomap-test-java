package com.acme.finance.taxops.nexus.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusRollupStores {
    private NexusRollupStores() {}

    public static NexusRollupStore newMemoryNexusRollupStore() {
        return new MemoryNexusRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusRollupStore newCachedNexusRollupStore(NexusRollupStore inner, int ttl, Clock clock) {
        return new CachedNexusRollupStore(inner, Caches.<NexusRollup>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<NexusRollup> findNexusRollups(NexusRollupStore store, NexusRollupQuery query) {
        return query.apply(store.list());
    }
}
