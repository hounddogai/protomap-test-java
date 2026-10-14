package com.acme.finance.spendctl.purchasecard.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardScheduleStores {
    private PurchaseCardScheduleStores() {}

    public static PurchaseCardScheduleStore newMemoryPurchaseCardScheduleStore() {
        return new MemoryPurchaseCardScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardScheduleStore newCachedPurchaseCardScheduleStore(PurchaseCardScheduleStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardScheduleStore(
                inner,
                Caches.<PurchaseCardSchedule>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PurchaseCardSchedule> findPurchaseCardSchedules(PurchaseCardScheduleStore store, PurchaseCardScheduleQuery query) {
        return query.apply(store.list());
    }
}
