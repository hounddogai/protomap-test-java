package com.acme.finance.investor.fund.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundBaselineStores {
    private FundBaselineStores() {}

    public static FundBaselineStore newMemoryFundBaselineStore() {
        return new MemoryFundBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundBaselineStore newCachedFundBaselineStore(FundBaselineStore inner, int ttl, Clock clock) {
        return new CachedFundBaselineStore(inner, Caches.<FundBaseline>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<FundBaseline> findFundBaselines(FundBaselineStore store, FundBaselineQuery query) {
        return query.apply(store.list());
    }
}
