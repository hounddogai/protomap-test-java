package com.acme.finance.spendctl.purchasecard.cardscore;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredPurchaseCardScoreStores {
    private TieredPurchaseCardScoreStores() {}

    public static TieredPurchaseCardScoreStore newMemoryTieredPurchaseCardScoreStore() {
        return new MemoryTieredPurchaseCardScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredPurchaseCardScoreStore newCachedTieredPurchaseCardScoreStore(TieredPurchaseCardScoreStore inner, int ttl, Clock clock) {
        return new CachedTieredPurchaseCardScoreStore(
                inner,
                Caches.<TieredPurchaseCardScore>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<TieredPurchaseCardScore> findTieredPurchaseCardScores(TieredPurchaseCardScoreStore store, TieredPurchaseCardScoreQuery query) {
        return query.apply(store.list());
    }
}
