package com.acme.finance.fpna.headcountplan.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanBaselineStores {
    private HeadcountPlanBaselineStores() {}

    public static HeadcountPlanBaselineStore newMemoryHeadcountPlanBaselineStore() {
        return new MemoryHeadcountPlanBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanBaselineStore newCachedHeadcountPlanBaselineStore(HeadcountPlanBaselineStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanBaselineStore(
                inner,
                Caches.<HeadcountPlanBaseline>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<HeadcountPlanBaseline> findHeadcountPlanBaselines(HeadcountPlanBaselineStore store, HeadcountPlanBaselineQuery query) {
        return query.apply(store.list());
    }
}
