package com.acme.finance.credit.limitbreach.breachsnapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledLimitBreachEntryStores {
    private ScheduledLimitBreachEntryStores() {}

    public static ScheduledLimitBreachEntryStore newMemoryScheduledLimitBreachEntryStore() {
        return new MemoryScheduledLimitBreachEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledLimitBreachEntryStore newCachedScheduledLimitBreachEntryStore(ScheduledLimitBreachEntryStore inner, int ttl, Clock clock) {
        return new CachedScheduledLimitBreachEntryStore(
                inner,
                Caches.<ScheduledLimitBreachEntry>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledLimitBreachEntry> findScheduledLimitBreachEntries(ScheduledLimitBreachEntryStore store, ScheduledLimitBreachEntryQuery query) {
        return query.apply(store.list());
    }
}
