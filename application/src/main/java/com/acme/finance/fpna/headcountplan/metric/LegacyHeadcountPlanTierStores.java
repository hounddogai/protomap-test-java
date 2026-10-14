package com.acme.finance.fpna.headcountplan.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyHeadcountPlanTierStores {
    private LegacyHeadcountPlanTierStores() {}

    public static LegacyHeadcountPlanTierStore newMemoryLegacyHeadcountPlanTierStore() {
        return new MemoryLegacyHeadcountPlanTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyHeadcountPlanTierStore newCachedLegacyHeadcountPlanTierStore(LegacyHeadcountPlanTierStore inner, int ttl, Clock clock) {
        return new CachedLegacyHeadcountPlanTierStore(
                inner,
                Caches.<LegacyHeadcountPlanTier>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LegacyHeadcountPlanTier> findLegacyHeadcountPlanTiers(LegacyHeadcountPlanTierStore store, LegacyHeadcountPlanTierQuery query) {
        return query.apply(store.list());
    }
}
