package com.acme.finance.taxops.provision.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientProvisionTierStores {
    private LenientProvisionTierStores() {}

    public static LenientProvisionTierStore newMemoryLenientProvisionTierStore() {
        return new MemoryLenientProvisionTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientProvisionTierStore newCachedLenientProvisionTierStore(LenientProvisionTierStore inner, int ttl, Clock clock) {
        return new CachedLenientProvisionTierStore(
                inner,
                Caches.<LenientProvisionTier>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LenientProvisionTier> findLenientProvisionTiers(LenientProvisionTierStore store, LenientProvisionTierQuery query) {
        return query.apply(store.list());
    }
}
