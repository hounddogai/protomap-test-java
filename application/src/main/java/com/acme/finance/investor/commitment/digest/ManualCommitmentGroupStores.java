package com.acme.finance.investor.commitment.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualCommitmentGroupStores {
    private ManualCommitmentGroupStores() {}

    public static ManualCommitmentGroupStore newMemoryManualCommitmentGroupStore() {
        return new MemoryManualCommitmentGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualCommitmentGroupStore newCachedManualCommitmentGroupStore(ManualCommitmentGroupStore inner, int ttl, Clock clock) {
        return new CachedManualCommitmentGroupStore(
                inner,
                Caches.<ManualCommitmentGroup>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ManualCommitmentGroup> findManualCommitmentGroups(ManualCommitmentGroupStore store, ManualCommitmentGroupQuery query) {
        return query.apply(store.list());
    }
}
