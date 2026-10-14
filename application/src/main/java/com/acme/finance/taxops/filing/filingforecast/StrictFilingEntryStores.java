package com.acme.finance.taxops.filing.filingforecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictFilingEntryStores {
    private StrictFilingEntryStores() {}

    public static StrictFilingEntryStore newMemoryStrictFilingEntryStore() {
        return new MemoryStrictFilingEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictFilingEntryStore newCachedStrictFilingEntryStore(StrictFilingEntryStore inner, int ttl, Clock clock) {
        return new CachedStrictFilingEntryStore(inner, Caches.<StrictFilingEntry>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<StrictFilingEntry> findStrictFilingEntries(StrictFilingEntryStore store, StrictFilingEntryQuery query) {
        return query.apply(store.list());
    }
}
