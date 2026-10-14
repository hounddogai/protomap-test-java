package com.acme.finance.taxops.nexus.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusGroupStores {
    private NexusGroupStores() {}

    public static NexusGroupStore newMemoryNexusGroupStore() {
        return new MemoryNexusGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusGroupStore newCachedNexusGroupStore(NexusGroupStore inner, int ttl, Clock clock) {
        return new CachedNexusGroupStore(inner, Caches.<NexusGroup>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<NexusGroup> findNexusGroups(NexusGroupStore store, NexusGroupQuery query) {
        return query.apply(store.list());
    }
}
