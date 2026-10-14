package com.acme.finance.revrec.standaloneprice.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StandalonePriceScoreStores {
    private StandalonePriceScoreStores() {}

    public static StandalonePriceScoreStore newMemoryStandalonePriceScoreStore() {
        return new MemoryStandalonePriceScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static StandalonePriceScoreStore newCachedStandalonePriceScoreStore(StandalonePriceScoreStore inner, int ttl, Clock clock) {
        return new CachedStandalonePriceScoreStore(
                inner,
                Caches.<StandalonePriceScore>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<StandalonePriceScore> findStandalonePriceScores(StandalonePriceScoreStore store, StandalonePriceScoreQuery query) {
        return query.apply(store.list());
    }
}
