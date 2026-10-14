package com.acme.finance.revrec.schedule.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalScheduleItemStores {
    private RegionalScheduleItemStores() {}

    public static RegionalScheduleItemStore newMemoryRegionalScheduleItemStore() {
        return new MemoryRegionalScheduleItemStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalScheduleItemStore newCachedRegionalScheduleItemStore(RegionalScheduleItemStore inner, int ttl, Clock clock) {
        return new CachedRegionalScheduleItemStore(
                inner,
                Caches.<RegionalScheduleItem>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RegionalScheduleItem> findRegionalScheduleItems(RegionalScheduleItemStore store, RegionalScheduleItemQuery query) {
        return query.apply(store.list());
    }
}
