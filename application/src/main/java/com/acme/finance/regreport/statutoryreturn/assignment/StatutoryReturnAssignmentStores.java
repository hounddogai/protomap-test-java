package com.acme.finance.regreport.statutoryreturn.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnAssignmentStores {
    private StatutoryReturnAssignmentStores() {}

    public static StatutoryReturnAssignmentStore newMemoryStatutoryReturnAssignmentStore() {
        return new MemoryStatutoryReturnAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnAssignmentStore newCachedStatutoryReturnAssignmentStore(StatutoryReturnAssignmentStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnAssignmentStore(
                inner,
                Caches.<StatutoryReturnAssignment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnAssignment> findStatutoryReturnAssignments(StatutoryReturnAssignmentStore store, StatutoryReturnAssignmentQuery query) {
        return query.apply(store.list());
    }
}
