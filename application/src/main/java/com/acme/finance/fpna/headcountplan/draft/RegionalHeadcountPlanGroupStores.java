package com.acme.finance.fpna.headcountplan.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalHeadcountPlanGroupStores {
    private RegionalHeadcountPlanGroupStores() {}

    public static RegionalHeadcountPlanGroupStore newMemoryRegionalHeadcountPlanGroupStore() {
        return new MemoryRegionalHeadcountPlanGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalHeadcountPlanGroupStore newCachedRegionalHeadcountPlanGroupStore(RegionalHeadcountPlanGroupStore inner, int ttl, Clock clock) {
        return new CachedRegionalHeadcountPlanGroupStore(
                inner,
                Caches.<RegionalHeadcountPlanGroup>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RegionalHeadcountPlanGroup> findRegionalHeadcountPlanGroups(RegionalHeadcountPlanGroupStore store, RegionalHeadcountPlanGroupQuery query) {
        return query.apply(store.list());
    }
}
