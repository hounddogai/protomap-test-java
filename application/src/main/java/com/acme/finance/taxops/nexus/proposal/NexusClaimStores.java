package com.acme.finance.taxops.nexus.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusClaimStores {
    private NexusClaimStores() {}

    public static NexusClaimStore newMemoryNexusClaimStore() {
        return new MemoryNexusClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusClaimStore newCachedNexusClaimStore(NexusClaimStore inner, int ttl, Clock clock) {
        return new CachedNexusClaimStore(inner, Caches.<NexusClaim>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<NexusClaim> findNexusClaims(NexusClaimStore store, NexusClaimQuery query) {
        return query.apply(store.list());
    }
}
