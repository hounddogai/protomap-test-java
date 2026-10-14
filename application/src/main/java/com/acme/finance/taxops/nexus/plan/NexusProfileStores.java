package com.acme.finance.taxops.nexus.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusProfileStores {
    private NexusProfileStores() {}

    public static NexusProfileStore newMemoryNexusProfileStore() {
        return new MemoryNexusProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusProfileStore newCachedNexusProfileStore(NexusProfileStore inner, int ttl, Clock clock) {
        return new CachedNexusProfileStore(inner, Caches.<NexusProfile>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<NexusProfile> findNexusProfiles(NexusProfileStore store, NexusProfileQuery query) {
        return query.apply(store.list());
    }
}
