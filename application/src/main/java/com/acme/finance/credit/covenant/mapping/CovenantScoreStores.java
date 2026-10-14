package com.acme.finance.credit.covenant.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantScoreStores {
    private CovenantScoreStores() {}

    public static CovenantScoreStore newMemoryCovenantScoreStore() {
        return new MemoryCovenantScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantScoreStore newCachedCovenantScoreStore(CovenantScoreStore inner, int ttl, Clock clock) {
        return new CachedCovenantScoreStore(inner, Caches.<CovenantScore>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<CovenantScore> findCovenantScores(CovenantScoreStore store, CovenantScoreQuery query) {
        return query.apply(store.list());
    }
}
