package com.acme.finance.fpna.driver.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingDriverRequestStores {
    private RollingDriverRequestStores() {}

    public static RollingDriverRequestStore newMemoryRollingDriverRequestStore() {
        return new MemoryRollingDriverRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingDriverRequestStore newCachedRollingDriverRequestStore(RollingDriverRequestStore inner, int ttl, Clock clock) {
        return new CachedRollingDriverRequestStore(
                inner,
                Caches.<RollingDriverRequest>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RollingDriverRequest> findRollingDriverRequests(RollingDriverRequestStore store, RollingDriverRequestQuery query) {
        return query.apply(store.list());
    }
}
