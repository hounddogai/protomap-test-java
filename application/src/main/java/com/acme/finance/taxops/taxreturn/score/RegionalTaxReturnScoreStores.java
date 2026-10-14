package com.acme.finance.taxops.taxreturn.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalTaxReturnScoreStores {
    private RegionalTaxReturnScoreStores() {}

    public static RegionalTaxReturnScoreStore newMemoryRegionalTaxReturnScoreStore() {
        return new MemoryRegionalTaxReturnScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalTaxReturnScoreStore newCachedRegionalTaxReturnScoreStore(RegionalTaxReturnScoreStore inner, int ttl, Clock clock) {
        return new CachedRegionalTaxReturnScoreStore(
                inner,
                Caches.<RegionalTaxReturnScore>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RegionalTaxReturnScore> findRegionalTaxReturnScores(RegionalTaxReturnScoreStore store, RegionalTaxReturnScoreQuery query) {
        return query.apply(store.list());
    }
}
