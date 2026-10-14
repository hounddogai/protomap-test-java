package com.acme.finance.closeops.journal.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class JournalMappingStores {
    private JournalMappingStores() {}

    public static JournalMappingStore newMemoryJournalMappingStore() {
        return new MemoryJournalMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static JournalMappingStore newCachedJournalMappingStore(JournalMappingStore inner, int ttl, Clock clock) {
        return new CachedJournalMappingStore(inner, Caches.<JournalMapping>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<JournalMapping> findJournalMappings(JournalMappingStore store, JournalMappingQuery query) {
        return query.apply(store.list());
    }
}
