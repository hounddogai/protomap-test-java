package com.acme.finance.fpna.driver.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictDriverTierStores {
    private StrictDriverTierStores() {}

    public static StrictDriverTierStore newMemoryStrictDriverTierStore() {
        return new MemoryStrictDriverTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictDriverTierStore newCachedStrictDriverTierStore(StrictDriverTierStore inner, int ttl, Clock clock) {
        return new CachedStrictDriverTierStore(inner, Caches.<StrictDriverTier>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<StrictDriverTier> findStrictDriverTiers(StrictDriverTierStore store, StrictDriverTierQuery query) {
        return query.apply(store.list());
    }
}
