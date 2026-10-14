package com.acme.finance.regreport.filing.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingScoreStores {
    private FilingScoreStores() {}

    public static FilingScoreStore newMemoryFilingScoreStore() {
        return new MemoryFilingScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingScoreStore newCachedFilingScoreStore(FilingScoreStore inner, int ttl, Clock clock) {
        return new CachedFilingScoreStore(inner, Caches.<FilingScore>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<FilingScore> findFilingScores(FilingScoreStore store, FilingScoreQuery query) {
        return query.apply(store.list());
    }
}
