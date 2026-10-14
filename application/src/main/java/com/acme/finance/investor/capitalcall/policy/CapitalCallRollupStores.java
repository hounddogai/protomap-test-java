package com.acme.finance.investor.capitalcall.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CapitalCallRollupStores {
    private CapitalCallRollupStores() {}

    public static CapitalCallRollupStore newMemoryCapitalCallRollupStore() {
        return new MemoryCapitalCallRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static CapitalCallRollupStore newCachedCapitalCallRollupStore(CapitalCallRollupStore inner, int ttl, Clock clock) {
        return new CachedCapitalCallRollupStore(inner, Caches.<CapitalCallRollup>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CapitalCallRollup> findCapitalCallRollups(CapitalCallRollupStore store, CapitalCallRollupQuery query) {
        return query.apply(store.list());
    }
}
