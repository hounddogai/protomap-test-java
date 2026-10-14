package com.acme.finance.investor.commitment.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedCommitmentBaselineStores {
    private WeightedCommitmentBaselineStores() {}

    public static WeightedCommitmentBaselineStore newMemoryWeightedCommitmentBaselineStore() {
        return new MemoryWeightedCommitmentBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedCommitmentBaselineStore newCachedWeightedCommitmentBaselineStore(WeightedCommitmentBaselineStore inner, int ttl, Clock clock) {
        return new CachedWeightedCommitmentBaselineStore(
                inner,
                Caches.<WeightedCommitmentBaseline>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<WeightedCommitmentBaseline> findWeightedCommitmentBaselines(WeightedCommitmentBaselineStore store, WeightedCommitmentBaselineQuery query) {
        return query.apply(store.list());
    }
}
