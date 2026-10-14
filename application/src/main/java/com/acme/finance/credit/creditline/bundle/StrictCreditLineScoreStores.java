package com.acme.finance.credit.creditline.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictCreditLineScoreStores {
    private StrictCreditLineScoreStores() {}

    public static StrictCreditLineScoreStore newMemoryStrictCreditLineScoreStore() {
        return new MemoryStrictCreditLineScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictCreditLineScoreStore newCachedStrictCreditLineScoreStore(StrictCreditLineScoreStore inner, int ttl, Clock clock) {
        return new CachedStrictCreditLineScoreStore(
                inner,
                Caches.<StrictCreditLineScore>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<StrictCreditLineScore> findStrictCreditLineScores(StrictCreditLineScoreStore store, StrictCreditLineScoreQuery query) {
        return query.apply(store.list());
    }
}
