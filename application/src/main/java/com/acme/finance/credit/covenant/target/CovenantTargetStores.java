package com.acme.finance.credit.covenant.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantTargetStores {
    private CovenantTargetStores() {}

    public static CovenantTargetStore newMemoryCovenantTargetStore() {
        return new MemoryCovenantTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantTargetStore newCachedCovenantTargetStore(CovenantTargetStore inner, int ttl, Clock clock) {
        return new CachedCovenantTargetStore(inner, Caches.<CovenantTarget>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<CovenantTarget> findCovenantTargets(CovenantTargetStore store, CovenantTargetQuery query) {
        return query.apply(store.list());
    }
}
