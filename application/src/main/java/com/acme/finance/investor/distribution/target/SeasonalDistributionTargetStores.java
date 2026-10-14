package com.acme.finance.investor.distribution.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalDistributionTargetStores {
    private SeasonalDistributionTargetStores() {}

    public static SeasonalDistributionTargetStore newMemorySeasonalDistributionTargetStore() {
        return new MemorySeasonalDistributionTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalDistributionTargetStore newCachedSeasonalDistributionTargetStore(SeasonalDistributionTargetStore inner, int ttl, Clock clock) {
        return new CachedSeasonalDistributionTargetStore(
                inner,
                Caches.<SeasonalDistributionTarget>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalDistributionTarget> findSeasonalDistributionTargets(SeasonalDistributionTargetStore store, SeasonalDistributionTargetQuery query) {
        return query.apply(store.list());
    }
}
