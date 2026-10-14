package com.acme.finance.revrec.standaloneprice.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryStandalonePriceScoreStores {
    private PrimaryStandalonePriceScoreStores() {}

    public static PrimaryStandalonePriceScoreStore newMemoryPrimaryStandalonePriceScoreStore() {
        return new MemoryPrimaryStandalonePriceScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryStandalonePriceScoreStore newCachedPrimaryStandalonePriceScoreStore(PrimaryStandalonePriceScoreStore inner, int ttl, Clock clock) {
        return new CachedPrimaryStandalonePriceScoreStore(
                inner,
                Caches.<PrimaryStandalonePriceScore>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryStandalonePriceScore> findPrimaryStandalonePriceScores(PrimaryStandalonePriceScoreStore store, PrimaryStandalonePriceScoreQuery query) {
        return query.apply(store.list());
    }
}
