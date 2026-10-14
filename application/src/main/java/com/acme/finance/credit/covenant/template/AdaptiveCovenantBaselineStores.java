package com.acme.finance.credit.covenant.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveCovenantBaselineStores {
    private AdaptiveCovenantBaselineStores() {}

    public static AdaptiveCovenantBaselineStore newMemoryAdaptiveCovenantBaselineStore() {
        return new MemoryAdaptiveCovenantBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveCovenantBaselineStore newCachedAdaptiveCovenantBaselineStore(AdaptiveCovenantBaselineStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveCovenantBaselineStore(
                inner,
                Caches.<AdaptiveCovenantBaseline>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveCovenantBaseline> findAdaptiveCovenantBaselines(AdaptiveCovenantBaselineStore store, AdaptiveCovenantBaselineQuery query) {
        return query.apply(store.list());
    }
}
