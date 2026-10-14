package com.acme.finance.fpna.driver.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DriverBaselineStores {
    private DriverBaselineStores() {}

    public static DriverBaselineStore newMemoryDriverBaselineStore() {
        return new MemoryDriverBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static DriverBaselineStore newCachedDriverBaselineStore(DriverBaselineStore inner, int ttl, Clock clock) {
        return new CachedDriverBaselineStore(inner, Caches.<DriverBaseline>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<DriverBaseline> findDriverBaselines(DriverBaselineStore store, DriverBaselineQuery query) {
        return query.apply(store.list());
    }
}
