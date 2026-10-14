package com.acme.finance.investor.fund.fundsnapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictFundSnapshotStores {
    private StrictFundSnapshotStores() {}

    public static StrictFundSnapshotStore newMemoryStrictFundSnapshotStore() {
        return new MemoryStrictFundSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictFundSnapshotStore newCachedStrictFundSnapshotStore(StrictFundSnapshotStore inner, int ttl, Clock clock) {
        return new CachedStrictFundSnapshotStore(inner, Caches.<StrictFundSnapshot>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<StrictFundSnapshot> findStrictFundSnapshots(StrictFundSnapshotStore store, StrictFundSnapshotQuery query) {
        return query.apply(store.list());
    }
}
