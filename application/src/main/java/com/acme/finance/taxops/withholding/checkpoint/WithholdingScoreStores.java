package com.acme.finance.taxops.withholding.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingScoreStores {
    private WithholdingScoreStores() {}

    public static WithholdingScoreStore newMemoryWithholdingScoreStore() {
        return new MemoryWithholdingScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingScoreStore newCachedWithholdingScoreStore(WithholdingScoreStore inner, int ttl, Clock clock) {
        return new CachedWithholdingScoreStore(inner, Caches.<WithholdingScore>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<WithholdingScore> findWithholdingScores(WithholdingScoreStore store, WithholdingScoreQuery query) {
        return query.apply(store.list());
    }
}
