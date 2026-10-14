package com.acme.finance.closeops.accrual.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedAccrualSnapshotStores {
    private WeightedAccrualSnapshotStores() {}

    public static WeightedAccrualSnapshotStore newMemoryWeightedAccrualSnapshotStore() {
        return new MemoryWeightedAccrualSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedAccrualSnapshotStore newCachedWeightedAccrualSnapshotStore(WeightedAccrualSnapshotStore inner, int ttl, Clock clock) {
        return new CachedWeightedAccrualSnapshotStore(
                inner,
                Caches.<WeightedAccrualSnapshot>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<WeightedAccrualSnapshot> findWeightedAccrualSnapshots(WeightedAccrualSnapshotStore store, WeightedAccrualSnapshotQuery query) {
        return query.apply(store.list());
    }
}
