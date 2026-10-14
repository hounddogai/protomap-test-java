package com.acme.finance.taxops.nexus.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyNexusEntryStores {
    private LegacyNexusEntryStores() {}

    public static LegacyNexusEntryStore newMemoryLegacyNexusEntryStore() {
        return new MemoryLegacyNexusEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyNexusEntryStore newCachedLegacyNexusEntryStore(LegacyNexusEntryStore inner, int ttl, Clock clock) {
        return new CachedLegacyNexusEntryStore(inner, Caches.<LegacyNexusEntry>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<LegacyNexusEntry> findLegacyNexusEntries(LegacyNexusEntryStore store, LegacyNexusEntryQuery query) {
        return query.apply(store.list());
    }
}
