package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalTierStores {
    private RenewalTierStores() {}

    public static RenewalTierStore newMemoryRenewalTierStore() {
        return new MemoryRenewalTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalTierStore newCachedRenewalTierStore(RenewalTierStore inner, int ttl, Clock clock) {
        return new CachedRenewalTierStore(inner, Caches.<RenewalTier>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<RenewalTier> findRenewalTiers(RenewalTierStore store, RenewalTierQuery query) {
        return query.apply(store.list());
    }
}
