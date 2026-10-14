package com.acme.finance.closeops.accrual.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualAdjustmentStores {
    private AccrualAdjustmentStores() {}

    public static AccrualAdjustmentStore newMemoryAccrualAdjustmentStore() {
        return new MemoryAccrualAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualAdjustmentStore newCachedAccrualAdjustmentStore(AccrualAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedAccrualAdjustmentStore(inner, Caches.<AccrualAdjustment>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<AccrualAdjustment> findAccrualAdjustments(AccrualAdjustmentStore store, AccrualAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
