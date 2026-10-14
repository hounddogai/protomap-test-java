package com.acme.finance.leasing.remeasurement.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementScoreStores {
    private RemeasurementScoreStores() {}

    public static RemeasurementScoreStore newMemoryRemeasurementScoreStore() {
        return new MemoryRemeasurementScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementScoreStore newCachedRemeasurementScoreStore(RemeasurementScoreStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementScoreStore(inner, Caches.<RemeasurementScore>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<RemeasurementScore> findRemeasurementScores(RemeasurementScoreStore store, RemeasurementScoreQuery query) {
        return query.apply(store.list());
    }
}
