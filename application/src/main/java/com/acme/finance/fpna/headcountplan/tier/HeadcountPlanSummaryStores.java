package com.acme.finance.fpna.headcountplan.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanSummaryStores {
    private HeadcountPlanSummaryStores() {}

    public static HeadcountPlanSummaryStore newMemoryHeadcountPlanSummaryStore() {
        return new MemoryHeadcountPlanSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanSummaryStore newCachedHeadcountPlanSummaryStore(HeadcountPlanSummaryStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanSummaryStore(
                inner,
                Caches.<HeadcountPlanSummary>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<HeadcountPlanSummary> findHeadcountPlanSummaries(HeadcountPlanSummaryStore store, HeadcountPlanSummaryQuery query) {
        return query.apply(store.list());
    }
}
