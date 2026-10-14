package com.acme.finance.closeops.elimination.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationScoreStores {
    private EliminationScoreStores() {}

    public static EliminationScoreStore newMemoryEliminationScoreStore() {
        return new MemoryEliminationScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationScoreStore newCachedEliminationScoreStore(EliminationScoreStore inner, int ttl, Clock clock) {
        return new CachedEliminationScoreStore(inner, Caches.<EliminationScore>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<EliminationScore> findEliminationScores(EliminationScoreStore store, EliminationScoreQuery query) {
        return query.apply(store.list());
    }
}
