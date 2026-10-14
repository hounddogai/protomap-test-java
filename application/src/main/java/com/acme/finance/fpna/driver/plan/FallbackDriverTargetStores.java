package com.acme.finance.fpna.driver.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackDriverTargetStores {
    private FallbackDriverTargetStores() {}

    public static FallbackDriverTargetStore newMemoryFallbackDriverTargetStore() {
        return new MemoryFallbackDriverTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackDriverTargetStore newCachedFallbackDriverTargetStore(FallbackDriverTargetStore inner, int ttl, Clock clock) {
        return new CachedFallbackDriverTargetStore(
                inner,
                Caches.<FallbackDriverTarget>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<FallbackDriverTarget> findFallbackDriverTargets(FallbackDriverTargetStore store, FallbackDriverTargetQuery query) {
        return query.apply(store.list());
    }
}
