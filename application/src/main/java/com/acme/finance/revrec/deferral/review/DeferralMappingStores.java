package com.acme.finance.revrec.deferral.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralMappingStores {
    private DeferralMappingStores() {}

    public static DeferralMappingStore newMemoryDeferralMappingStore() {
        return new MemoryDeferralMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralMappingStore newCachedDeferralMappingStore(DeferralMappingStore inner, int ttl, Clock clock) {
        return new CachedDeferralMappingStore(inner, Caches.<DeferralMapping>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<DeferralMapping> findDeferralMappings(DeferralMappingStore store, DeferralMappingQuery query) {
        return query.apply(store.list());
    }
}
