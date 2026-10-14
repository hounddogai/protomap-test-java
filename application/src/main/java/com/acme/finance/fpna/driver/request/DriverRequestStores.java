package com.acme.finance.fpna.driver.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DriverRequestStores {
    private DriverRequestStores() {}

    public static DriverRequestStore newMemoryDriverRequestStore() {
        return new MemoryDriverRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static DriverRequestStore newCachedDriverRequestStore(DriverRequestStore inner, int ttl, Clock clock) {
        return new CachedDriverRequestStore(inner, Caches.<DriverRequest>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<DriverRequest> findDriverRequests(DriverRequestStore store, DriverRequestQuery query) {
        return query.apply(store.list());
    }
}
