package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanOverrideStores {
    private HeadcountPlanOverrideStores() {}

    public static HeadcountPlanOverrideStore newMemoryHeadcountPlanOverrideStore() {
        return new MemoryHeadcountPlanOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanOverrideStore newCachedHeadcountPlanOverrideStore(HeadcountPlanOverrideStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanOverrideStore(
                inner,
                Caches.<HeadcountPlanOverride>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<HeadcountPlanOverride> findHeadcountPlanOverrides(HeadcountPlanOverrideStore store, HeadcountPlanOverrideQuery query) {
        return query.apply(store.list());
    }
}
