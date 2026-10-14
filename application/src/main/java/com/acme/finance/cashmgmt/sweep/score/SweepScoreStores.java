package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepScoreStores {
    private SweepScoreStores() {}

    public static SweepScoreStore newMemorySweepScoreStore() {
        return new MemorySweepScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepScoreStore newCachedSweepScoreStore(SweepScoreStore inner, int ttl, Clock clock) {
        return new CachedSweepScoreStore(inner, Caches.<SweepScore>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<SweepScore> findSweepScores(SweepScoreStore store, SweepScoreQuery query) {
        return query.apply(store.list());
    }
}
