package com.acme.finance.regreport.filing.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedFilingSnapshotStores {
    private WeightedFilingSnapshotStores() {}

    public static WeightedFilingSnapshotStore newMemoryWeightedFilingSnapshotStore() {
        return new MemoryWeightedFilingSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedFilingSnapshotStore newCachedWeightedFilingSnapshotStore(WeightedFilingSnapshotStore inner, int ttl, Clock clock) {
        return new CachedWeightedFilingSnapshotStore(
                inner,
                Caches.<WeightedFilingSnapshot>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<WeightedFilingSnapshot> findWeightedFilingSnapshots(WeightedFilingSnapshotStore store, WeightedFilingSnapshotQuery query) {
        return query.apply(store.list());
    }
}
