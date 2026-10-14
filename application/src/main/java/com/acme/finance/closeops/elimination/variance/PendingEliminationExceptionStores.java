package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingEliminationExceptionStores {
    private PendingEliminationExceptionStores() {}

    public static PendingEliminationExceptionStore newMemoryPendingEliminationExceptionStore() {
        return new MemoryPendingEliminationExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingEliminationExceptionStore newCachedPendingEliminationExceptionStore(PendingEliminationExceptionStore inner, int ttl, Clock clock) {
        return new CachedPendingEliminationExceptionStore(
                inner,
                Caches.<PendingEliminationException>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PendingEliminationException> findPendingEliminationExceptions(PendingEliminationExceptionStore store, PendingEliminationExceptionQuery query) {
        return query.apply(store.list());
    }
}
