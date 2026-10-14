package com.acme.finance.cashmgmt.cashposition.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultCashPositionAssignmentStores {
    private DefaultCashPositionAssignmentStores() {}

    public static DefaultCashPositionAssignmentStore newMemoryDefaultCashPositionAssignmentStore() {
        return new MemoryDefaultCashPositionAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultCashPositionAssignmentStore newCachedDefaultCashPositionAssignmentStore(DefaultCashPositionAssignmentStore inner, int ttl, Clock clock) {
        return new CachedDefaultCashPositionAssignmentStore(
                inner,
                Caches.<DefaultCashPositionAssignment>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<DefaultCashPositionAssignment> findDefaultCashPositionAssignments(DefaultCashPositionAssignmentStore store, DefaultCashPositionAssignmentQuery query) {
        return query.apply(store.list());
    }
}
