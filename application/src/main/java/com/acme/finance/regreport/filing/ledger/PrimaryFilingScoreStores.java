package com.acme.finance.regreport.filing.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryFilingScoreStores {
    private PrimaryFilingScoreStores() {}

    public static PrimaryFilingScoreStore newMemoryPrimaryFilingScoreStore() {
        return new MemoryPrimaryFilingScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryFilingScoreStore newCachedPrimaryFilingScoreStore(PrimaryFilingScoreStore inner, int ttl, Clock clock) {
        return new CachedPrimaryFilingScoreStore(inner, Caches.<PrimaryFilingScore>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<PrimaryFilingScore> findPrimaryFilingScores(PrimaryFilingScoreStore store, PrimaryFilingScoreQuery query) {
        return query.apply(store.list());
    }
}
