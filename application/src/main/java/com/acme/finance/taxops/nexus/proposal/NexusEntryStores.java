package com.acme.finance.taxops.nexus.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusEntryStores {
    private NexusEntryStores() {}

    public static NexusEntryStore newMemoryNexusEntryStore() {
        return new MemoryNexusEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusEntryStore newCachedNexusEntryStore(NexusEntryStore inner, int ttl, Clock clock) {
        return new CachedNexusEntryStore(inner, Caches.<NexusEntry>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<NexusEntry> findNexusEntries(NexusEntryStore store, NexusEntryQuery query) {
        return query.apply(store.list());
    }
}
