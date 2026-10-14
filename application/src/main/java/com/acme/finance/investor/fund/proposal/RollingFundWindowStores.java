package com.acme.finance.investor.fund.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingFundWindowStores {
    private RollingFundWindowStores() {}

    public static RollingFundWindowStore newMemoryRollingFundWindowStore() {
        return new MemoryRollingFundWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingFundWindowStore newCachedRollingFundWindowStore(RollingFundWindowStore inner, int ttl, Clock clock) {
        return new CachedRollingFundWindowStore(inner, Caches.<RollingFundWindow>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<RollingFundWindow> findRollingFundWindows(RollingFundWindowStore store, RollingFundWindowQuery query) {
        return query.apply(store.list());
    }
}
