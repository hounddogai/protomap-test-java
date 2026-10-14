package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalEliminationScoreStores {
    private GlobalEliminationScoreStores() {}

    public static GlobalEliminationScoreStore newMemoryGlobalEliminationScoreStore() {
        return new MemoryGlobalEliminationScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalEliminationScoreStore newCachedGlobalEliminationScoreStore(GlobalEliminationScoreStore inner, int ttl, Clock clock) {
        return new CachedGlobalEliminationScoreStore(
                inner,
                Caches.<GlobalEliminationScore>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<GlobalEliminationScore> findGlobalEliminationScores(GlobalEliminationScoreStore store, GlobalEliminationScoreQuery query) {
        return query.apply(store.list());
    }
}
