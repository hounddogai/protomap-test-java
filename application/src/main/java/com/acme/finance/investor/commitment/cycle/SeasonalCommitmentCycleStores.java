package com.acme.finance.investor.commitment.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalCommitmentCycleStores {
    private SeasonalCommitmentCycleStores() {}

    public static SeasonalCommitmentCycleStore newMemorySeasonalCommitmentCycleStore() {
        return new MemorySeasonalCommitmentCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalCommitmentCycleStore newCachedSeasonalCommitmentCycleStore(SeasonalCommitmentCycleStore inner, int ttl, Clock clock) {
        return new CachedSeasonalCommitmentCycleStore(
                inner,
                Caches.<SeasonalCommitmentCycle>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalCommitmentCycle> findSeasonalCommitmentCycles(SeasonalCommitmentCycleStore store, SeasonalCommitmentCycleQuery query) {
        return query.apply(store.list());
    }
}
