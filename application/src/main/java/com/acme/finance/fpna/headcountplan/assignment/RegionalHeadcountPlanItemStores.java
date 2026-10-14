package com.acme.finance.fpna.headcountplan.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalHeadcountPlanItemStores {
    private RegionalHeadcountPlanItemStores() {}

    public static RegionalHeadcountPlanItemStore newMemoryRegionalHeadcountPlanItemStore() {
        return new MemoryRegionalHeadcountPlanItemStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalHeadcountPlanItemStore newCachedRegionalHeadcountPlanItemStore(RegionalHeadcountPlanItemStore inner, int ttl, Clock clock) {
        return new CachedRegionalHeadcountPlanItemStore(
                inner,
                Caches.<RegionalHeadcountPlanItem>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RegionalHeadcountPlanItem> findRegionalHeadcountPlanItems(RegionalHeadcountPlanItemStore store, RegionalHeadcountPlanItemQuery query) {
        return query.apply(store.list());
    }
}
