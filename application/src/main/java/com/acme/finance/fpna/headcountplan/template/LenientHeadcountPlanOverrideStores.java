package com.acme.finance.fpna.headcountplan.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientHeadcountPlanOverrideStores {
    private LenientHeadcountPlanOverrideStores() {}

    public static LenientHeadcountPlanOverrideStore newMemoryLenientHeadcountPlanOverrideStore() {
        return new MemoryLenientHeadcountPlanOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientHeadcountPlanOverrideStore newCachedLenientHeadcountPlanOverrideStore(LenientHeadcountPlanOverrideStore inner, int ttl, Clock clock) {
        return new CachedLenientHeadcountPlanOverrideStore(
                inner,
                Caches.<LenientHeadcountPlanOverride>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LenientHeadcountPlanOverride> findLenientHeadcountPlanOverrides(LenientHeadcountPlanOverrideStore store, LenientHeadcountPlanOverrideQuery query) {
        return query.apply(store.list());
    }
}
