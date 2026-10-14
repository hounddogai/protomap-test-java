package com.acme.finance.taxops.nexus.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingNexusEntryStores {
    private RollingNexusEntryStores() {}

    public static RollingNexusEntryStore newMemoryRollingNexusEntryStore() {
        return new MemoryRollingNexusEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingNexusEntryStore newCachedRollingNexusEntryStore(RollingNexusEntryStore inner, int ttl, Clock clock) {
        return new CachedRollingNexusEntryStore(inner, Caches.<RollingNexusEntry>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<RollingNexusEntry> findRollingNexusEntries(RollingNexusEntryStore store, RollingNexusEntryQuery query) {
        return query.apply(store.list());
    }
}
