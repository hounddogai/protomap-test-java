package com.acme.finance.regreport.validation.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictValidationScoreStores {
    private StrictValidationScoreStores() {}

    public static StrictValidationScoreStore newMemoryStrictValidationScoreStore() {
        return new MemoryStrictValidationScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictValidationScoreStore newCachedStrictValidationScoreStore(StrictValidationScoreStore inner, int ttl, Clock clock) {
        return new CachedStrictValidationScoreStore(
                inner,
                Caches.<StrictValidationScore>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StrictValidationScore> findStrictValidationScores(StrictValidationScoreStore store, StrictValidationScoreQuery query) {
        return query.apply(store.list());
    }
}
