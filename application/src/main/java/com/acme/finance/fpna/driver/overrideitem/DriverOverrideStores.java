package com.acme.finance.fpna.driver.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DriverOverrideStores {
    private DriverOverrideStores() {}

    public static DriverOverrideStore newMemoryDriverOverrideStore() {
        return new MemoryDriverOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static DriverOverrideStore newCachedDriverOverrideStore(DriverOverrideStore inner, int ttl, Clock clock) {
        return new CachedDriverOverrideStore(inner, Caches.<DriverOverride>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<DriverOverride> findDriverOverrides(DriverOverrideStore store, DriverOverrideQuery query) {
        return query.apply(store.list());
    }
}
