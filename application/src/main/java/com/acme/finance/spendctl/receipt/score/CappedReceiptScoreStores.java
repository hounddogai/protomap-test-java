package com.acme.finance.spendctl.receipt.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedReceiptScoreStores {
    private CappedReceiptScoreStores() {}

    public static CappedReceiptScoreStore newMemoryCappedReceiptScoreStore() {
        return new MemoryCappedReceiptScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedReceiptScoreStore newCachedCappedReceiptScoreStore(CappedReceiptScoreStore inner, int ttl, Clock clock) {
        return new CachedCappedReceiptScoreStore(inner, Caches.<CappedReceiptScore>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<CappedReceiptScore> findCappedReceiptScores(CappedReceiptScoreStore store, CappedReceiptScoreQuery query) {
        return query.apply(store.list());
    }
}
