package com.acme.finance.investor.fund.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundScoreStores {
    private FundScoreStores() {}

    public static FundScoreStore newMemoryFundScoreStore() {
        return new MemoryFundScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundScoreStore newCachedFundScoreStore(FundScoreStore inner, int ttl, Clock clock) {
        return new CachedFundScoreStore(inner, Caches.<FundScore>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<FundScore> findFundScores(FundScoreStore store, FundScoreQuery query) {
        return query.apply(store.list());
    }
}
