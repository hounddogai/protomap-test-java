package com.acme.finance.taxops.nexus.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusTargetStores {
    private NexusTargetStores() {}

    public static NexusTargetStore newMemoryNexusTargetStore() {
        return new MemoryNexusTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusTargetStore newCachedNexusTargetStore(NexusTargetStore inner, int ttl, Clock clock) {
        return new CachedNexusTargetStore(inner, Caches.<NexusTarget>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<NexusTarget> findNexusTargets(NexusTargetStore store, NexusTargetQuery query) {
        return query.apply(store.list());
    }
}
