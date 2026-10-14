package com.acme.finance.closeops.elimination.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationExceptionStores {
    private EliminationExceptionStores() {}

    public static EliminationExceptionStore newMemoryEliminationExceptionStore() {
        return new MemoryEliminationExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationExceptionStore newCachedEliminationExceptionStore(EliminationExceptionStore inner, int ttl, Clock clock) {
        return new CachedEliminationExceptionStore(
                inner,
                Caches.<EliminationException>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<EliminationException> findEliminationExceptions(EliminationExceptionStore store, EliminationExceptionQuery query) {
        return query.apply(store.list());
    }
}
