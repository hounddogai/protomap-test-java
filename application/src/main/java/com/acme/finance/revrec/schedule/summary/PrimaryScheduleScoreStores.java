package com.acme.finance.revrec.schedule.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryScheduleScoreStores {
    private PrimaryScheduleScoreStores() {}

    public static PrimaryScheduleScoreStore newMemoryPrimaryScheduleScoreStore() {
        return new MemoryPrimaryScheduleScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryScheduleScoreStore newCachedPrimaryScheduleScoreStore(PrimaryScheduleScoreStore inner, int ttl, Clock clock) {
        return new CachedPrimaryScheduleScoreStore(
                inner,
                Caches.<PrimaryScheduleScore>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryScheduleScore> findPrimaryScheduleScores(PrimaryScheduleScoreStore store, PrimaryScheduleScoreQuery query) {
        return query.apply(store.list());
    }
}
