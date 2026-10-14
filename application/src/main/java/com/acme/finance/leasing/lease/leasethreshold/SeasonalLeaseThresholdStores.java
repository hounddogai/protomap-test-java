package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalLeaseThresholdStores {
    private SeasonalLeaseThresholdStores() {}

    public static SeasonalLeaseThresholdStore newMemorySeasonalLeaseThresholdStore() {
        return new MemorySeasonalLeaseThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalLeaseThresholdStore newCachedSeasonalLeaseThresholdStore(SeasonalLeaseThresholdStore inner, int ttl, Clock clock) {
        return new CachedSeasonalLeaseThresholdStore(
                inner,
                Caches.<SeasonalLeaseThreshold>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalLeaseThreshold> findSeasonalLeaseThresholds(SeasonalLeaseThresholdStore store, SeasonalLeaseThresholdQuery query) {
        return query.apply(store.list());
    }
}
