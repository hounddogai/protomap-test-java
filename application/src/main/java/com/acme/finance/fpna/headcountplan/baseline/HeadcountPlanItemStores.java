package com.acme.finance.fpna.headcountplan.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanItemStores {
    private HeadcountPlanItemStores() {}

    public static HeadcountPlanItemStore newMemoryHeadcountPlanItemStore() {
        return new MemoryHeadcountPlanItemStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanItemStore newCachedHeadcountPlanItemStore(HeadcountPlanItemStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanItemStore(inner, Caches.<HeadcountPlanItem>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<HeadcountPlanItem> findHeadcountPlanItems(HeadcountPlanItemStore store, HeadcountPlanItemQuery query) {
        return query.apply(store.list());
    }
}
