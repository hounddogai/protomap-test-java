package com.acme.finance.closeops.consolidation.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationScoreStores {
    private ConsolidationScoreStores() {}

    public static ConsolidationScoreStore newMemoryConsolidationScoreStore() {
        return new MemoryConsolidationScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationScoreStore newCachedConsolidationScoreStore(ConsolidationScoreStore inner, int ttl, Clock clock) {
        return new CachedConsolidationScoreStore(inner, Caches.<ConsolidationScore>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ConsolidationScore> findConsolidationScores(ConsolidationScoreStore store, ConsolidationScoreQuery query) {
        return query.apply(store.list());
    }
}
