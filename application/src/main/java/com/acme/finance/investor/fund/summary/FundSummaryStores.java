package com.acme.finance.investor.fund.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundSummaryStores {
    private FundSummaryStores() {}

    public static FundSummaryStore newMemoryFundSummaryStore() {
        return new MemoryFundSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundSummaryStore newCachedFundSummaryStore(FundSummaryStore inner, int ttl, Clock clock) {
        return new CachedFundSummaryStore(inner, Caches.<FundSummary>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<FundSummary> findFundSummaries(FundSummaryStore store, FundSummaryQuery query) {
        return query.apply(store.list());
    }
}
