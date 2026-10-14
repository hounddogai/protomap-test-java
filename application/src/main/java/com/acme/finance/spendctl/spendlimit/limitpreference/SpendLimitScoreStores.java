package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitScoreStores {
    private SpendLimitScoreStores() {}

    public static SpendLimitScoreStore newMemorySpendLimitScoreStore() {
        return new MemorySpendLimitScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitScoreStore newCachedSpendLimitScoreStore(SpendLimitScoreStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitScoreStore(inner, Caches.<SpendLimitScore>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<SpendLimitScore> findSpendLimitScores(SpendLimitScoreStore store, SpendLimitScoreQuery query) {
        return query.apply(store.list());
    }
}
