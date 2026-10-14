package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredDriverOverrideStores {
    private TieredDriverOverrideStores() {}

    public static TieredDriverOverrideStore newMemoryTieredDriverOverrideStore() {
        return new MemoryTieredDriverOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredDriverOverrideStore newCachedTieredDriverOverrideStore(TieredDriverOverrideStore inner, int ttl, Clock clock) {
        return new CachedTieredDriverOverrideStore(
                inner,
                Caches.<TieredDriverOverride>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<TieredDriverOverride> findTieredDriverOverrides(TieredDriverOverrideStore store, TieredDriverOverrideQuery query) {
        return query.apply(store.list());
    }
}
