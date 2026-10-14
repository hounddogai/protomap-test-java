package com.acme.finance.taxops.nexus.nexusdigest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedNexusWindowStores {
    private CappedNexusWindowStores() {}

    public static CappedNexusWindowStore newMemoryCappedNexusWindowStore() {
        return new MemoryCappedNexusWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedNexusWindowStore newCachedCappedNexusWindowStore(CappedNexusWindowStore inner, int ttl, Clock clock) {
        return new CachedCappedNexusWindowStore(inner, Caches.<CappedNexusWindow>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<CappedNexusWindow> findCappedNexusWindows(CappedNexusWindowStore store, CappedNexusWindowQuery query) {
        return query.apply(store.list());
    }
}
