package com.acme.finance.closeops.periodclose.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseScoreStores {
    private PeriodCloseScoreStores() {}

    public static PeriodCloseScoreStore newMemoryPeriodCloseScoreStore() {
        return new MemoryPeriodCloseScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseScoreStore newCachedPeriodCloseScoreStore(PeriodCloseScoreStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseScoreStore(inner, Caches.<PeriodCloseScore>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<PeriodCloseScore> findPeriodCloseScores(PeriodCloseScoreStore store, PeriodCloseScoreQuery query) {
        return query.apply(store.list());
    }
}
