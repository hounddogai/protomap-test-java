package com.acme.finance.credit.covenant.covenantclaim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantExceptionStores {
    private CovenantExceptionStores() {}

    public static CovenantExceptionStore newMemoryCovenantExceptionStore() {
        return new MemoryCovenantExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantExceptionStore newCachedCovenantExceptionStore(CovenantExceptionStore inner, int ttl, Clock clock) {
        return new CachedCovenantExceptionStore(inner, Caches.<CovenantException>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<CovenantException> findCovenantExceptions(CovenantExceptionStore store, CovenantExceptionQuery query) {
        return query.apply(store.list());
    }
}
