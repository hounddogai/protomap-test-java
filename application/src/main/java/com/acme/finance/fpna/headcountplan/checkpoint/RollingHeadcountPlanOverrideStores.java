package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingHeadcountPlanOverrideStores {
    private RollingHeadcountPlanOverrideStores() {}

    public static RollingHeadcountPlanOverrideStore newMemoryRollingHeadcountPlanOverrideStore() {
        return new MemoryRollingHeadcountPlanOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingHeadcountPlanOverrideStore newCachedRollingHeadcountPlanOverrideStore(RollingHeadcountPlanOverrideStore inner, int ttl, Clock clock) {
        return new CachedRollingHeadcountPlanOverrideStore(
                inner,
                Caches.<RollingHeadcountPlanOverride>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RollingHeadcountPlanOverride> findRollingHeadcountPlanOverrides(RollingHeadcountPlanOverrideStore store, RollingHeadcountPlanOverrideQuery query) {
        return query.apply(store.list());
    }
}
