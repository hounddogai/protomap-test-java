package com.acme.finance.closeops.elimination.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictEliminationExceptionStores {
    private StrictEliminationExceptionStores() {}

    public static StrictEliminationExceptionStore newMemoryStrictEliminationExceptionStore() {
        return new MemoryStrictEliminationExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictEliminationExceptionStore newCachedStrictEliminationExceptionStore(StrictEliminationExceptionStore inner, int ttl, Clock clock) {
        return new CachedStrictEliminationExceptionStore(
                inner,
                Caches.<StrictEliminationException>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StrictEliminationException> findStrictEliminationExceptions(StrictEliminationExceptionStore store, StrictEliminationExceptionQuery query) {
        return query.apply(store.list());
    }
}
