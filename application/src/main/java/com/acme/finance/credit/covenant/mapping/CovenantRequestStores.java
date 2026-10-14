package com.acme.finance.credit.covenant.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantRequestStores {
    private CovenantRequestStores() {}

    public static CovenantRequestStore newMemoryCovenantRequestStore() {
        return new MemoryCovenantRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantRequestStore newCachedCovenantRequestStore(CovenantRequestStore inner, int ttl, Clock clock) {
        return new CachedCovenantRequestStore(inner, Caches.<CovenantRequest>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<CovenantRequest> findCovenantRequests(CovenantRequestStore store, CovenantRequestQuery query) {
        return query.apply(store.list());
    }
}
