package com.acme.finance.investor.capitalcall.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingCapitalCallOverrideStores {
    private PendingCapitalCallOverrideStores() {}

    public static PendingCapitalCallOverrideStore newMemoryPendingCapitalCallOverrideStore() {
        return new MemoryPendingCapitalCallOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingCapitalCallOverrideStore newCachedPendingCapitalCallOverrideStore(PendingCapitalCallOverrideStore inner, int ttl, Clock clock) {
        return new CachedPendingCapitalCallOverrideStore(
                inner,
                Caches.<PendingCapitalCallOverride>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PendingCapitalCallOverride> findPendingCapitalCallOverrides(PendingCapitalCallOverrideStore store, PendingCapitalCallOverrideQuery query) {
        return query.apply(store.list());
    }
}
