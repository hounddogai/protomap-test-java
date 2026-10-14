package com.acme.finance.regreport.submission.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedSubmissionCycleStores {
    private WeightedSubmissionCycleStores() {}

    public static WeightedSubmissionCycleStore newMemoryWeightedSubmissionCycleStore() {
        return new MemoryWeightedSubmissionCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedSubmissionCycleStore newCachedWeightedSubmissionCycleStore(WeightedSubmissionCycleStore inner, int ttl, Clock clock) {
        return new CachedWeightedSubmissionCycleStore(
                inner,
                Caches.<WeightedSubmissionCycle>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedSubmissionCycle> findWeightedSubmissionCycles(WeightedSubmissionCycleStore store, WeightedSubmissionCycleQuery query) {
        return query.apply(store.list());
    }
}
