package com.acme.finance.regreport.filing.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualFilingTierStores {
    private ManualFilingTierStores() {}

    public static ManualFilingTierStore newMemoryManualFilingTierStore() {
        return new MemoryManualFilingTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualFilingTierStore newCachedManualFilingTierStore(ManualFilingTierStore inner, int ttl, Clock clock) {
        return new CachedManualFilingTierStore(inner, Caches.<ManualFilingTier>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ManualFilingTier> findManualFilingTiers(ManualFilingTierStore store, ManualFilingTierQuery query) {
        return query.apply(store.list());
    }
}
