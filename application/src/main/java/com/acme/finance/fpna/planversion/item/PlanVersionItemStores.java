package com.acme.finance.fpna.planversion.item;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionItemStores {
    private PlanVersionItemStores() {}

    public static PlanVersionItemStore newMemoryPlanVersionItemStore() {
        return new MemoryPlanVersionItemStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionItemStore newCachedPlanVersionItemStore(PlanVersionItemStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionItemStore(inner, Caches.<PlanVersionItem>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<PlanVersionItem> findPlanVersionItems(PlanVersionItemStore store, PlanVersionItemQuery query) {
        return query.apply(store.list());
    }
}
