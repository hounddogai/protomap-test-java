package com.acme.finance.investor.capitalcall.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CapitalCallTierStores {
    private CapitalCallTierStores() {}

    public static CapitalCallTierStore newMemoryCapitalCallTierStore() {
        return new MemoryCapitalCallTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static CapitalCallTierStore newCachedCapitalCallTierStore(CapitalCallTierStore inner, int ttl, Clock clock) {
        return new CachedCapitalCallTierStore(inner, Caches.<CapitalCallTier>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<CapitalCallTier> findCapitalCallTiers(CapitalCallTierStore store, CapitalCallTierQuery query) {
        return query.apply(store.list());
    }
}
