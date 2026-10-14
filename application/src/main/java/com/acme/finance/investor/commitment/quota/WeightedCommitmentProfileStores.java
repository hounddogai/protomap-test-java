package com.acme.finance.investor.commitment.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedCommitmentProfileStores {
    private WeightedCommitmentProfileStores() {}

    public static WeightedCommitmentProfileStore newMemoryWeightedCommitmentProfileStore() {
        return new MemoryWeightedCommitmentProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedCommitmentProfileStore newCachedWeightedCommitmentProfileStore(WeightedCommitmentProfileStore inner, int ttl, Clock clock) {
        return new CachedWeightedCommitmentProfileStore(
                inner,
                Caches.<WeightedCommitmentProfile>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<WeightedCommitmentProfile> findWeightedCommitmentProfiles(WeightedCommitmentProfileStore store, WeightedCommitmentProfileQuery query) {
        return query.apply(store.list());
    }
}
