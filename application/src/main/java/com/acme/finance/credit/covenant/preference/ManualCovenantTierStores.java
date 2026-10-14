package com.acme.finance.credit.covenant.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualCovenantTierStores {
    private ManualCovenantTierStores() {}

    public static ManualCovenantTierStore newMemoryManualCovenantTierStore() {
        return new MemoryManualCovenantTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualCovenantTierStore newCachedManualCovenantTierStore(ManualCovenantTierStore inner, int ttl, Clock clock) {
        return new CachedManualCovenantTierStore(inner, Caches.<ManualCovenantTier>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ManualCovenantTier> findManualCovenantTiers(ManualCovenantTierStore store, ManualCovenantTierQuery query) {
        return query.apply(store.list());
    }
}
