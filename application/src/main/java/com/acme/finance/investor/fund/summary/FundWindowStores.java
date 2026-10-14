package com.acme.finance.investor.fund.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundWindowStores {
    private FundWindowStores() {}

    public static FundWindowStore newMemoryFundWindowStore() {
        return new MemoryFundWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundWindowStore newCachedFundWindowStore(FundWindowStore inner, int ttl, Clock clock) {
        return new CachedFundWindowStore(inner, Caches.<FundWindow>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<FundWindow> findFundWindows(FundWindowStore store, FundWindowQuery query) {
        return query.apply(store.list());
    }
}
