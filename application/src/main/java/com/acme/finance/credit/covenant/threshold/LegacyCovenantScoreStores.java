package com.acme.finance.credit.covenant.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyCovenantScoreStores {
    private LegacyCovenantScoreStores() {}

    public static LegacyCovenantScoreStore newMemoryLegacyCovenantScoreStore() {
        return new MemoryLegacyCovenantScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyCovenantScoreStore newCachedLegacyCovenantScoreStore(LegacyCovenantScoreStore inner, int ttl, Clock clock) {
        return new CachedLegacyCovenantScoreStore(inner, Caches.<LegacyCovenantScore>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<LegacyCovenantScore> findLegacyCovenantScores(LegacyCovenantScoreStore store, LegacyCovenantScoreQuery query) {
        return query.apply(store.list());
    }
}
