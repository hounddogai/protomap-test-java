package com.acme.finance.closeops.consolidation.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationEntryStores {
    private ConsolidationEntryStores() {}

    public static ConsolidationEntryStore newMemoryConsolidationEntryStore() {
        return new MemoryConsolidationEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationEntryStore newCachedConsolidationEntryStore(ConsolidationEntryStore inner, int ttl, Clock clock) {
        return new CachedConsolidationEntryStore(inner, Caches.<ConsolidationEntry>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ConsolidationEntry> findConsolidationEntries(ConsolidationEntryStore store, ConsolidationEntryQuery query) {
        return query.apply(store.list());
    }
}
