package com.acme.finance.cashmgmt.cashposition.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionScoreStores {
    private CashPositionScoreStores() {}

    public static CashPositionScoreStore newMemoryCashPositionScoreStore() {
        return new MemoryCashPositionScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionScoreStore newCachedCashPositionScoreStore(CashPositionScoreStore inner, int ttl, Clock clock) {
        return new CachedCashPositionScoreStore(inner, Caches.<CashPositionScore>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<CashPositionScore> findCashPositionScores(CashPositionScoreStore store, CashPositionScoreQuery query) {
        return query.apply(store.list());
    }
}
