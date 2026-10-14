package com.acme.finance.taxops.nexus.nexusestimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusBundleStores {
    private NexusBundleStores() {}

    public static NexusBundleStore newMemoryNexusBundleStore() {
        return new MemoryNexusBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusBundleStore newCachedNexusBundleStore(NexusBundleStore inner, int ttl, Clock clock) {
        return new CachedNexusBundleStore(inner, Caches.<NexusBundle>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<NexusBundle> findNexusBundles(NexusBundleStore store, NexusBundleQuery query) {
        return query.apply(store.list());
    }
}
