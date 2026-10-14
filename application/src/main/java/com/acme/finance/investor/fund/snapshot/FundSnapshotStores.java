package com.acme.finance.investor.fund.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundSnapshotStores {
    private FundSnapshotStores() {}

    public static FundSnapshotStore newMemoryFundSnapshotStore() {
        return new MemoryFundSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundSnapshotStore newCachedFundSnapshotStore(FundSnapshotStore inner, int ttl, Clock clock) {
        return new CachedFundSnapshotStore(inner, Caches.<FundSnapshot>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<FundSnapshot> findFundSnapshots(FundSnapshotStore store, FundSnapshotQuery query) {
        return query.apply(store.list());
    }
}
