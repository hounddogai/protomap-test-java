package com.acme.finance.spendctl.spendlimit.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitSnapshotStores {
    private SpendLimitSnapshotStores() {}

    public static SpendLimitSnapshotStore newMemorySpendLimitSnapshotStore() {
        return new MemorySpendLimitSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitSnapshotStore newCachedSpendLimitSnapshotStore(SpendLimitSnapshotStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitSnapshotStore(inner, Caches.<SpendLimitSnapshot>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<SpendLimitSnapshot> findSpendLimitSnapshots(SpendLimitSnapshotStore store, SpendLimitSnapshotQuery query) {
        return query.apply(store.list());
    }
}
