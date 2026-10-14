package com.acme.finance.fpna.driver.driverrule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackDriverBaselineStores {
    private FallbackDriverBaselineStores() {}

    public static FallbackDriverBaselineStore newMemoryFallbackDriverBaselineStore() {
        return new MemoryFallbackDriverBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackDriverBaselineStore newCachedFallbackDriverBaselineStore(FallbackDriverBaselineStore inner, int ttl, Clock clock) {
        return new CachedFallbackDriverBaselineStore(
                inner,
                Caches.<FallbackDriverBaseline>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<FallbackDriverBaseline> findFallbackDriverBaselines(FallbackDriverBaselineStore store, FallbackDriverBaselineQuery query) {
        return query.apply(store.list());
    }
}
