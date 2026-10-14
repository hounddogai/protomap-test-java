package com.acme.finance.investor.distribution.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalDistributionSnapshotStores {
    private SeasonalDistributionSnapshotStores() {}

    public static SeasonalDistributionSnapshotStore newMemorySeasonalDistributionSnapshotStore() {
        return new MemorySeasonalDistributionSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalDistributionSnapshotStore newCachedSeasonalDistributionSnapshotStore(SeasonalDistributionSnapshotStore inner, int ttl, Clock clock) {
        return new CachedSeasonalDistributionSnapshotStore(
                inner,
                Caches.<SeasonalDistributionSnapshot>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalDistributionSnapshot> findSeasonalDistributionSnapshots(SeasonalDistributionSnapshotStore store, SeasonalDistributionSnapshotQuery query) {
        return query.apply(store.list());
    }
}
