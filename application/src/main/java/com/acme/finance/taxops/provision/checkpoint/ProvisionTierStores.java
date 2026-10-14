package com.acme.finance.taxops.provision.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionTierStores {
    private ProvisionTierStores() {}

    public static ProvisionTierStore newMemoryProvisionTierStore() {
        return new MemoryProvisionTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionTierStore newCachedProvisionTierStore(ProvisionTierStore inner, int ttl, Clock clock) {
        return new CachedProvisionTierStore(inner, Caches.<ProvisionTier>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ProvisionTier> findProvisionTiers(ProvisionTierStore store, ProvisionTierQuery query) {
        return query.apply(store.list());
    }
}
