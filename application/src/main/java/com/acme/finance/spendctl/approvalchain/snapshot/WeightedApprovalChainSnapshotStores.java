package com.acme.finance.spendctl.approvalchain.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedApprovalChainSnapshotStores {
    private WeightedApprovalChainSnapshotStores() {}

    public static WeightedApprovalChainSnapshotStore newMemoryWeightedApprovalChainSnapshotStore() {
        return new MemoryWeightedApprovalChainSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedApprovalChainSnapshotStore newCachedWeightedApprovalChainSnapshotStore(WeightedApprovalChainSnapshotStore inner, int ttl, Clock clock) {
        return new CachedWeightedApprovalChainSnapshotStore(
                inner,
                Caches.<WeightedApprovalChainSnapshot>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<WeightedApprovalChainSnapshot> findWeightedApprovalChainSnapshots(WeightedApprovalChainSnapshotStore store, WeightedApprovalChainSnapshotQuery query) {
        return query.apply(store.list());
    }
}
