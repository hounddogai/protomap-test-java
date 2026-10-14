package com.acme.finance.spendctl.purchasecard.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryPurchaseCardScheduleStores {
    private PrimaryPurchaseCardScheduleStores() {}

    public static PrimaryPurchaseCardScheduleStore newMemoryPrimaryPurchaseCardScheduleStore() {
        return new MemoryPrimaryPurchaseCardScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryPurchaseCardScheduleStore newCachedPrimaryPurchaseCardScheduleStore(PrimaryPurchaseCardScheduleStore inner, int ttl, Clock clock) {
        return new CachedPrimaryPurchaseCardScheduleStore(
                inner,
                Caches.<PrimaryPurchaseCardSchedule>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryPurchaseCardSchedule> findPrimaryPurchaseCardSchedules(PrimaryPurchaseCardScheduleStore store, PrimaryPurchaseCardScheduleQuery query) {
        return query.apply(store.list());
    }
}
