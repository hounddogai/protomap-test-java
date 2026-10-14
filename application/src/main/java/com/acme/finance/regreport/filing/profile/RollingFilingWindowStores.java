package com.acme.finance.regreport.filing.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingFilingWindowStores {
    private RollingFilingWindowStores() {}

    public static RollingFilingWindowStore newMemoryRollingFilingWindowStore() {
        return new MemoryRollingFilingWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingFilingWindowStore newCachedRollingFilingWindowStore(RollingFilingWindowStore inner, int ttl, Clock clock) {
        return new CachedRollingFilingWindowStore(
                inner,
                Caches.<RollingFilingWindow>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RollingFilingWindow> findRollingFilingWindows(RollingFilingWindowStore store, RollingFilingWindowQuery query) {
        return query.apply(store.list());
    }
}
