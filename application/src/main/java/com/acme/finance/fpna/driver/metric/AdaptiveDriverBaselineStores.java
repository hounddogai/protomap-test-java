package com.acme.finance.fpna.driver.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveDriverBaselineStores {
    private AdaptiveDriverBaselineStores() {}

    public static AdaptiveDriverBaselineStore newMemoryAdaptiveDriverBaselineStore() {
        return new MemoryAdaptiveDriverBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveDriverBaselineStore newCachedAdaptiveDriverBaselineStore(AdaptiveDriverBaselineStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveDriverBaselineStore(
                inner,
                Caches.<AdaptiveDriverBaseline>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveDriverBaseline> findAdaptiveDriverBaselines(AdaptiveDriverBaselineStore store, AdaptiveDriverBaselineQuery query) {
        return query.apply(store.list());
    }
}
