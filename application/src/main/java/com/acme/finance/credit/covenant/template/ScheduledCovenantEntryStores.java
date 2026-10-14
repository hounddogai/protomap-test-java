package com.acme.finance.credit.covenant.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledCovenantEntryStores {
    private ScheduledCovenantEntryStores() {}

    public static ScheduledCovenantEntryStore newMemoryScheduledCovenantEntryStore() {
        return new MemoryScheduledCovenantEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledCovenantEntryStore newCachedScheduledCovenantEntryStore(ScheduledCovenantEntryStore inner, int ttl, Clock clock) {
        return new CachedScheduledCovenantEntryStore(
                inner,
                Caches.<ScheduledCovenantEntry>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledCovenantEntry> findScheduledCovenantEntries(ScheduledCovenantEntryStore store, ScheduledCovenantEntryQuery query) {
        return query.apply(store.list());
    }
}
