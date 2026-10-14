package com.acme.finance.closeops.elimination.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationRequestStores {
    private EliminationRequestStores() {}

    public static EliminationRequestStore newMemoryEliminationRequestStore() {
        return new MemoryEliminationRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationRequestStore newCachedEliminationRequestStore(EliminationRequestStore inner, int ttl, Clock clock) {
        return new CachedEliminationRequestStore(inner, Caches.<EliminationRequest>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<EliminationRequest> findEliminationRequests(EliminationRequestStore store, EliminationRequestQuery query) {
        return query.apply(store.list());
    }
}
