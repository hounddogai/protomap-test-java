package com.acme.finance.closeops.elimination.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationGroupStores {
    private EliminationGroupStores() {}

    public static EliminationGroupStore newMemoryEliminationGroupStore() {
        return new MemoryEliminationGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationGroupStore newCachedEliminationGroupStore(EliminationGroupStore inner, int ttl, Clock clock) {
        return new CachedEliminationGroupStore(inner, Caches.<EliminationGroup>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<EliminationGroup> findEliminationGroups(EliminationGroupStore store, EliminationGroupQuery query) {
        return query.apply(store.list());
    }
}
