package com.acme.finance.fpna.headcountplan.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientHeadcountPlanSummaryStores {
    private LenientHeadcountPlanSummaryStores() {}

    public static LenientHeadcountPlanSummaryStore newMemoryLenientHeadcountPlanSummaryStore() {
        return new MemoryLenientHeadcountPlanSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientHeadcountPlanSummaryStore newCachedLenientHeadcountPlanSummaryStore(LenientHeadcountPlanSummaryStore inner, int ttl, Clock clock) {
        return new CachedLenientHeadcountPlanSummaryStore(
                inner,
                Caches.<LenientHeadcountPlanSummary>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LenientHeadcountPlanSummary> findLenientHeadcountPlanSummaries(LenientHeadcountPlanSummaryStore store, LenientHeadcountPlanSummaryQuery query) {
        return query.apply(store.list());
    }
}
