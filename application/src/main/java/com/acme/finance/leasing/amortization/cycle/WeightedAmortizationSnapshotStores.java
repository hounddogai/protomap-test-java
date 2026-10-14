package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedAmortizationSnapshotStores {
    private WeightedAmortizationSnapshotStores() {}

    public static WeightedAmortizationSnapshotStore newMemoryWeightedAmortizationSnapshotStore() {
        return new MemoryWeightedAmortizationSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedAmortizationSnapshotStore newCachedWeightedAmortizationSnapshotStore(WeightedAmortizationSnapshotStore inner, int ttl, Clock clock) {
        return new CachedWeightedAmortizationSnapshotStore(
                inner,
                Caches.<WeightedAmortizationSnapshot>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<WeightedAmortizationSnapshot> findWeightedAmortizationSnapshots(WeightedAmortizationSnapshotStore store, WeightedAmortizationSnapshotQuery query) {
        return query.apply(store.list());
    }
}
