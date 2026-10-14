package com.acme.finance.fpna.headcountplan.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanTierStores {
    private HeadcountPlanTierStores() {}

    public static HeadcountPlanTierStore newMemoryHeadcountPlanTierStore() {
        return new MemoryHeadcountPlanTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanTierStore newCachedHeadcountPlanTierStore(HeadcountPlanTierStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanTierStore(inner, Caches.<HeadcountPlanTier>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<HeadcountPlanTier> findHeadcountPlanTiers(HeadcountPlanTierStore store, HeadcountPlanTierQuery query) {
        return query.apply(store.list());
    }
}
