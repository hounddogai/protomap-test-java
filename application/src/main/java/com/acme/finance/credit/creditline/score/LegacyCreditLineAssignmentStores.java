package com.acme.finance.credit.creditline.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyCreditLineAssignmentStores {
    private LegacyCreditLineAssignmentStores() {}

    public static LegacyCreditLineAssignmentStore newMemoryLegacyCreditLineAssignmentStore() {
        return new MemoryLegacyCreditLineAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyCreditLineAssignmentStore newCachedLegacyCreditLineAssignmentStore(LegacyCreditLineAssignmentStore inner, int ttl, Clock clock) {
        return new CachedLegacyCreditLineAssignmentStore(
                inner,
                Caches.<LegacyCreditLineAssignment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LegacyCreditLineAssignment> findLegacyCreditLineAssignments(LegacyCreditLineAssignmentStore store, LegacyCreditLineAssignmentQuery query) {
        return query.apply(store.list());
    }
}
