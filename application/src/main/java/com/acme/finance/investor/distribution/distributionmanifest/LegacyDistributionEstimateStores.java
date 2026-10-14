package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyDistributionEstimateStores {
    private LegacyDistributionEstimateStores() {}

    public static LegacyDistributionEstimateStore newMemoryLegacyDistributionEstimateStore() {
        return new MemoryLegacyDistributionEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyDistributionEstimateStore newCachedLegacyDistributionEstimateStore(LegacyDistributionEstimateStore inner, int ttl, Clock clock) {
        return new CachedLegacyDistributionEstimateStore(
                inner,
                Caches.<LegacyDistributionEstimate>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LegacyDistributionEstimate> findLegacyDistributionEstimates(LegacyDistributionEstimateStore store, LegacyDistributionEstimateQuery query) {
        return query.apply(store.list());
    }
}
