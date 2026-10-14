package com.acme.finance.closeops.accrual.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualTierStores {
    private AccrualTierStores() {}

    public static AccrualTierStore newMemoryAccrualTierStore() {
        return new MemoryAccrualTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualTierStore newCachedAccrualTierStore(AccrualTierStore inner, int ttl, Clock clock) {
        return new CachedAccrualTierStore(inner, Caches.<AccrualTier>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AccrualTier> findAccrualTiers(AccrualTierStore store, AccrualTierQuery query) {
        return query.apply(store.list());
    }
}
