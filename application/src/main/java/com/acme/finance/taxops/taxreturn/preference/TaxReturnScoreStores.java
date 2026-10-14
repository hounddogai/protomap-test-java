package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnScoreStores {
    private TaxReturnScoreStores() {}

    public static TaxReturnScoreStore newMemoryTaxReturnScoreStore() {
        return new MemoryTaxReturnScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnScoreStore newCachedTaxReturnScoreStore(TaxReturnScoreStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnScoreStore(inner, Caches.<TaxReturnScore>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<TaxReturnScore> findTaxReturnScores(TaxReturnScoreStore store, TaxReturnScoreQuery query) {
        return query.apply(store.list());
    }
}
