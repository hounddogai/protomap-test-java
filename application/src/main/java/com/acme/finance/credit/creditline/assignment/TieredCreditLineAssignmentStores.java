package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredCreditLineAssignmentStores {
    private TieredCreditLineAssignmentStores() {}

    public static TieredCreditLineAssignmentStore newMemoryTieredCreditLineAssignmentStore() {
        return new MemoryTieredCreditLineAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredCreditLineAssignmentStore newCachedTieredCreditLineAssignmentStore(TieredCreditLineAssignmentStore inner, int ttl, Clock clock) {
        return new CachedTieredCreditLineAssignmentStore(
                inner,
                Caches.<TieredCreditLineAssignment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<TieredCreditLineAssignment> findTieredCreditLineAssignments(TieredCreditLineAssignmentStore store, TieredCreditLineAssignmentQuery query) {
        return query.apply(store.list());
    }
}
