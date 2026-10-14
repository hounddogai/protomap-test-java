package com.acme.finance.investor.fund.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingFundSnapshotStores {
    private RollingFundSnapshotStores() {}

    public static RollingFundSnapshotStore newMemoryRollingFundSnapshotStore() {
        return new MemoryRollingFundSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingFundSnapshotStore newCachedRollingFundSnapshotStore(RollingFundSnapshotStore inner, int ttl, Clock clock) {
        return new CachedRollingFundSnapshotStore(
                inner,
                Caches.<RollingFundSnapshot>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RollingFundSnapshot> findRollingFundSnapshots(RollingFundSnapshotStore store, RollingFundSnapshotQuery query) {
        return query.apply(store.list());
    }
}
