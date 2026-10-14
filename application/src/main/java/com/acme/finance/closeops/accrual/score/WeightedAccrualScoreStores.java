package com.acme.finance.closeops.accrual.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedAccrualScoreStores {
    private WeightedAccrualScoreStores() {}

    public static WeightedAccrualScoreStore newMemoryWeightedAccrualScoreStore() {
        return new MemoryWeightedAccrualScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedAccrualScoreStore newCachedWeightedAccrualScoreStore(WeightedAccrualScoreStore inner, int ttl, Clock clock) {
        return new CachedWeightedAccrualScoreStore(
                inner,
                Caches.<WeightedAccrualScore>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<WeightedAccrualScore> findWeightedAccrualScores(WeightedAccrualScoreStore store, WeightedAccrualScoreQuery query) {
        return query.apply(store.list());
    }
}
