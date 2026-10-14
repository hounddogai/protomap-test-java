package com.acme.finance.cashmgmt.cashposition.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientCashPositionScoreStores {
    private LenientCashPositionScoreStores() {}

    public static LenientCashPositionScoreStore newMemoryLenientCashPositionScoreStore() {
        return new MemoryLenientCashPositionScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientCashPositionScoreStore newCachedLenientCashPositionScoreStore(LenientCashPositionScoreStore inner, int ttl, Clock clock) {
        return new CachedLenientCashPositionScoreStore(
                inner,
                Caches.<LenientCashPositionScore>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LenientCashPositionScore> findLenientCashPositionScores(LenientCashPositionScoreStore store, LenientCashPositionScoreQuery query) {
        return query.apply(store.list());
    }
}
