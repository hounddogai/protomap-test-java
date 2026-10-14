package com.acme.finance.investor.distribution.distributionsnapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyDistributionSnapshotStores {
    private LegacyDistributionSnapshotStores() {}

    public static LegacyDistributionSnapshotStore newMemoryLegacyDistributionSnapshotStore() {
        return new MemoryLegacyDistributionSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyDistributionSnapshotStore newCachedLegacyDistributionSnapshotStore(LegacyDistributionSnapshotStore inner, int ttl, Clock clock) {
        return new CachedLegacyDistributionSnapshotStore(
                inner,
                Caches.<LegacyDistributionSnapshot>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LegacyDistributionSnapshot> findLegacyDistributionSnapshots(LegacyDistributionSnapshotStore store, LegacyDistributionSnapshotQuery query) {
        return query.apply(store.list());
    }
}
