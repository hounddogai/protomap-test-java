package com.acme.finance.taxops.nexus.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingNexusEntryStores {
    private PendingNexusEntryStores() {}

    public static PendingNexusEntryStore newMemoryPendingNexusEntryStore() {
        return new MemoryPendingNexusEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingNexusEntryStore newCachedPendingNexusEntryStore(PendingNexusEntryStore inner, int ttl, Clock clock) {
        return new CachedPendingNexusEntryStore(inner, Caches.<PendingNexusEntry>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<PendingNexusEntry> findPendingNexusEntries(PendingNexusEntryStore store, PendingNexusEntryQuery query) {
        return query.apply(store.list());
    }
}
