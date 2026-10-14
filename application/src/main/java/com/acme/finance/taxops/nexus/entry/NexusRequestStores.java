package com.acme.finance.taxops.nexus.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusRequestStores {
    private NexusRequestStores() {}

    public static NexusRequestStore newMemoryNexusRequestStore() {
        return new MemoryNexusRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusRequestStore newCachedNexusRequestStore(NexusRequestStore inner, int ttl, Clock clock) {
        return new CachedNexusRequestStore(inner, Caches.<NexusRequest>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<NexusRequest> findNexusRequests(NexusRequestStore store, NexusRequestQuery query) {
        return query.apply(store.list());
    }
}
