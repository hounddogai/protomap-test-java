package com.acme.finance.closeops.elimination.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationAssignmentStores {
    private EliminationAssignmentStores() {}

    public static EliminationAssignmentStore newMemoryEliminationAssignmentStore() {
        return new MemoryEliminationAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationAssignmentStore newCachedEliminationAssignmentStore(EliminationAssignmentStore inner, int ttl, Clock clock) {
        return new CachedEliminationAssignmentStore(
                inner,
                Caches.<EliminationAssignment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<EliminationAssignment> findEliminationAssignments(EliminationAssignmentStore store, EliminationAssignmentQuery query) {
        return query.apply(store.list());
    }
}
