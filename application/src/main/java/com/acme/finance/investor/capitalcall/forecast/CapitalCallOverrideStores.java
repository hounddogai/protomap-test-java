package com.acme.finance.investor.capitalcall.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CapitalCallOverrideStores {
    private CapitalCallOverrideStores() {}

    public static CapitalCallOverrideStore newMemoryCapitalCallOverrideStore() {
        return new MemoryCapitalCallOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static CapitalCallOverrideStore newCachedCapitalCallOverrideStore(CapitalCallOverrideStore inner, int ttl, Clock clock) {
        return new CachedCapitalCallOverrideStore(
                inner,
                Caches.<CapitalCallOverride>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<CapitalCallOverride> findCapitalCallOverrides(CapitalCallOverrideStore store, CapitalCallOverrideQuery query) {
        return query.apply(store.list());
    }
}
