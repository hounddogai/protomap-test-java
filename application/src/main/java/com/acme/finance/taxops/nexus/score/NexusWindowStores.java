package com.acme.finance.taxops.nexus.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusWindowStores {
    private NexusWindowStores() {}

    public static NexusWindowStore newMemoryNexusWindowStore() {
        return new MemoryNexusWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusWindowStore newCachedNexusWindowStore(NexusWindowStore inner, int ttl, Clock clock) {
        return new CachedNexusWindowStore(inner, Caches.<NexusWindow>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<NexusWindow> findNexusWindows(NexusWindowStore store, NexusWindowQuery query) {
        return query.apply(store.list());
    }
}
