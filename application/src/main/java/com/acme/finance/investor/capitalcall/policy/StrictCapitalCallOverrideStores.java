package com.acme.finance.investor.capitalcall.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictCapitalCallOverrideStores {
    private StrictCapitalCallOverrideStores() {}

    public static StrictCapitalCallOverrideStore newMemoryStrictCapitalCallOverrideStore() {
        return new MemoryStrictCapitalCallOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictCapitalCallOverrideStore newCachedStrictCapitalCallOverrideStore(StrictCapitalCallOverrideStore inner, int ttl, Clock clock) {
        return new CachedStrictCapitalCallOverrideStore(
                inner,
                Caches.<StrictCapitalCallOverride>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StrictCapitalCallOverride> findStrictCapitalCallOverrides(StrictCapitalCallOverrideStore store, StrictCapitalCallOverrideQuery query) {
        return query.apply(store.list());
    }
}
