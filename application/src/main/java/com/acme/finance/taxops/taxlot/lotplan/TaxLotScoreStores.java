package com.acme.finance.taxops.taxlot.lotplan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotScoreStores {
    private TaxLotScoreStores() {}

    public static TaxLotScoreStore newMemoryTaxLotScoreStore() {
        return new MemoryTaxLotScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotScoreStore newCachedTaxLotScoreStore(TaxLotScoreStore inner, int ttl, Clock clock) {
        return new CachedTaxLotScoreStore(inner, Caches.<TaxLotScore>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<TaxLotScore> findTaxLotScores(TaxLotScoreStore store, TaxLotScoreQuery query) {
        return query.apply(store.list());
    }
}
