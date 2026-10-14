package com.acme.finance.revrec.schedule.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduleScoreStores {
    private ScheduleScoreStores() {}

    public static ScheduleScoreStore newMemoryScheduleScoreStore() {
        return new MemoryScheduleScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduleScoreStore newCachedScheduleScoreStore(ScheduleScoreStore inner, int ttl, Clock clock) {
        return new CachedScheduleScoreStore(inner, Caches.<ScheduleScore>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ScheduleScore> findScheduleScores(ScheduleScoreStore store, ScheduleScoreQuery query) {
        return query.apply(store.list());
    }
}
