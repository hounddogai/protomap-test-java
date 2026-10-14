package com.acme.finance.closeops.accrual.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualScoreStores {
    private AccrualScoreStores() {}

    public static AccrualScoreStore newMemoryAccrualScoreStore() {
        return new MemoryAccrualScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualScoreStore newCachedAccrualScoreStore(AccrualScoreStore inner, int ttl, Clock clock) {
        return new CachedAccrualScoreStore(inner, Caches.<AccrualScore>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AccrualScore> findAccrualScores(AccrualScoreStore store, AccrualScoreQuery query) {
        return query.apply(store.list());
    }
}
