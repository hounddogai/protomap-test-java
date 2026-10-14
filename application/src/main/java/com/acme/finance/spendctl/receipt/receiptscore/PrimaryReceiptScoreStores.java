package com.acme.finance.spendctl.receipt.receiptscore;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryReceiptScoreStores {
    private PrimaryReceiptScoreStores() {}

    public static PrimaryReceiptScoreStore newMemoryPrimaryReceiptScoreStore() {
        return new MemoryPrimaryReceiptScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryReceiptScoreStore newCachedPrimaryReceiptScoreStore(PrimaryReceiptScoreStore inner, int ttl, Clock clock) {
        return new CachedPrimaryReceiptScoreStore(
                inner,
                Caches.<PrimaryReceiptScore>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryReceiptScore> findPrimaryReceiptScores(PrimaryReceiptScoreStore store, PrimaryReceiptScoreQuery query) {
        return query.apply(store.list());
    }
}
