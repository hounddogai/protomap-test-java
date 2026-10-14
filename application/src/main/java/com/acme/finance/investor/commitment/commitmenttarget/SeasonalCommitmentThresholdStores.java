package com.acme.finance.investor.commitment.commitmenttarget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalCommitmentThresholdStores {
    private SeasonalCommitmentThresholdStores() {}

    public static SeasonalCommitmentThresholdStore newMemorySeasonalCommitmentThresholdStore() {
        return new MemorySeasonalCommitmentThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalCommitmentThresholdStore newCachedSeasonalCommitmentThresholdStore(SeasonalCommitmentThresholdStore inner, int ttl, Clock clock) {
        return new CachedSeasonalCommitmentThresholdStore(
                inner,
                Caches.<SeasonalCommitmentThreshold>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalCommitmentThreshold> findSeasonalCommitmentThresholds(SeasonalCommitmentThresholdStore store, SeasonalCommitmentThresholdQuery query) {
        return query.apply(store.list());
    }
}
