package com.acme.finance.fpna.headcountplan.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalHeadcountPlanTierStores {
    private RegionalHeadcountPlanTierStores() {}

    public static RegionalHeadcountPlanTierStore newMemoryRegionalHeadcountPlanTierStore() {
        return new MemoryRegionalHeadcountPlanTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalHeadcountPlanTierStore newCachedRegionalHeadcountPlanTierStore(RegionalHeadcountPlanTierStore inner, int ttl, Clock clock) {
        return new CachedRegionalHeadcountPlanTierStore(
                inner,
                Caches.<RegionalHeadcountPlanTier>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RegionalHeadcountPlanTier> findRegionalHeadcountPlanTiers(RegionalHeadcountPlanTierStore store, RegionalHeadcountPlanTierQuery query) {
        return query.apply(store.list());
    }
}
