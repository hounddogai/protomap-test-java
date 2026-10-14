package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualPoolScoreStores {
    private ManualPoolScoreStores() {}

    public static ManualPoolScoreStore newMemoryManualPoolScoreStore() {
        return new MemoryManualPoolScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualPoolScoreStore newCachedManualPoolScoreStore(ManualPoolScoreStore inner, int ttl, Clock clock) {
        return new CachedManualPoolScoreStore(inner, Caches.<ManualPoolScore>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ManualPoolScore> findManualPoolScores(ManualPoolScoreStore store, ManualPoolScoreQuery query) {
        return query.apply(store.list());
    }
}
