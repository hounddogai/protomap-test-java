package com.acme.finance.fpna.planversion.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingPlanVersionItemStores {
    private PendingPlanVersionItemStores() {}

    public static PendingPlanVersionItemStore newMemoryPendingPlanVersionItemStore() {
        return new MemoryPendingPlanVersionItemStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingPlanVersionItemStore newCachedPendingPlanVersionItemStore(PendingPlanVersionItemStore inner, int ttl, Clock clock) {
        return new CachedPendingPlanVersionItemStore(
                inner,
                Caches.<PendingPlanVersionItem>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PendingPlanVersionItem> findPendingPlanVersionItems(PendingPlanVersionItemStore store, PendingPlanVersionItemQuery query) {
        return query.apply(store.list());
    }
}
