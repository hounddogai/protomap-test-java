package com.acme.finance.spendctl.purchasecard.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictPurchaseCardScheduleStores {
    private StrictPurchaseCardScheduleStores() {}

    public static StrictPurchaseCardScheduleStore newMemoryStrictPurchaseCardScheduleStore() {
        return new MemoryStrictPurchaseCardScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictPurchaseCardScheduleStore newCachedStrictPurchaseCardScheduleStore(StrictPurchaseCardScheduleStore inner, int ttl, Clock clock) {
        return new CachedStrictPurchaseCardScheduleStore(
                inner,
                Caches.<StrictPurchaseCardSchedule>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<StrictPurchaseCardSchedule> findStrictPurchaseCardSchedules(StrictPurchaseCardScheduleStore store, StrictPurchaseCardScheduleQuery query) {
        return query.apply(store.list());
    }
}
