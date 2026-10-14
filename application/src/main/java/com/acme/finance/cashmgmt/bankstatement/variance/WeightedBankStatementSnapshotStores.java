package com.acme.finance.cashmgmt.bankstatement.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedBankStatementSnapshotStores {
    private WeightedBankStatementSnapshotStores() {}

    public static WeightedBankStatementSnapshotStore newMemoryWeightedBankStatementSnapshotStore() {
        return new MemoryWeightedBankStatementSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedBankStatementSnapshotStore newCachedWeightedBankStatementSnapshotStore(WeightedBankStatementSnapshotStore inner, int ttl, Clock clock) {
        return new CachedWeightedBankStatementSnapshotStore(
                inner,
                Caches.<WeightedBankStatementSnapshot>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedBankStatementSnapshot> findWeightedBankStatementSnapshots(WeightedBankStatementSnapshotStore store, WeightedBankStatementSnapshotQuery query) {
        return query.apply(store.list());
    }
}
