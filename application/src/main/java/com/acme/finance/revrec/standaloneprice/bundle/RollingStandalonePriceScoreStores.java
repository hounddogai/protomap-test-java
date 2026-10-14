package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingStandalonePriceScoreStores {
    private RollingStandalonePriceScoreStores() {}

    public static RollingStandalonePriceScoreStore newMemoryRollingStandalonePriceScoreStore() {
        return new MemoryRollingStandalonePriceScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingStandalonePriceScoreStore newCachedRollingStandalonePriceScoreStore(RollingStandalonePriceScoreStore inner, int ttl, Clock clock) {
        return new CachedRollingStandalonePriceScoreStore(
                inner,
                Caches.<RollingStandalonePriceScore>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RollingStandalonePriceScore> findRollingStandalonePriceScores(RollingStandalonePriceScoreStore store, RollingStandalonePriceScoreQuery query) {
        return query.apply(store.list());
    }
}
