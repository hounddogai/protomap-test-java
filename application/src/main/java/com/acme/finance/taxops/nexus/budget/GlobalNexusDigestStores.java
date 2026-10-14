package com.acme.finance.taxops.nexus.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalNexusDigestStores {
    private GlobalNexusDigestStores() {}

    public static GlobalNexusDigestStore newMemoryGlobalNexusDigestStore() {
        return new MemoryGlobalNexusDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalNexusDigestStore newCachedGlobalNexusDigestStore(GlobalNexusDigestStore inner, int ttl, Clock clock) {
        return new CachedGlobalNexusDigestStore(inner, Caches.<GlobalNexusDigest>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<GlobalNexusDigest> findGlobalNexusDigests(GlobalNexusDigestStore store, GlobalNexusDigestQuery query) {
        return query.apply(store.list());
    }
}
