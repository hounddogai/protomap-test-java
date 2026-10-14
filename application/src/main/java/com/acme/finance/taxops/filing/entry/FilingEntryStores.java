package com.acme.finance.taxops.filing.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingEntryStores {
    private FilingEntryStores() {}

    public static FilingEntryStore newMemoryFilingEntryStore() {
        return new MemoryFilingEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingEntryStore newCachedFilingEntryStore(FilingEntryStore inner, int ttl, Clock clock) {
        return new CachedFilingEntryStore(inner, Caches.<FilingEntry>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<FilingEntry> findFilingEntries(FilingEntryStore store, FilingEntryQuery query) {
        return query.apply(store.list());
    }
}
