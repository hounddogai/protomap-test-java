package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedPlanVersionItemStores {
    private CappedPlanVersionItemStores() {}

    public static CappedPlanVersionItemStore newMemoryCappedPlanVersionItemStore() {
        return new MemoryCappedPlanVersionItemStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedPlanVersionItemStore newCachedCappedPlanVersionItemStore(CappedPlanVersionItemStore inner, int ttl, Clock clock) {
        return new CachedCappedPlanVersionItemStore(
                inner,
                Caches.<CappedPlanVersionItem>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<CappedPlanVersionItem> findCappedPlanVersionItems(CappedPlanVersionItemStore store, CappedPlanVersionItemQuery query) {
        return query.apply(store.list());
    }
}
