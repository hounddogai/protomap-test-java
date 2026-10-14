package com.acme.finance.cashmgmt.cashposition.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionAssignmentStores {
    private CashPositionAssignmentStores() {}

    public static CashPositionAssignmentStore newMemoryCashPositionAssignmentStore() {
        return new MemoryCashPositionAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionAssignmentStore newCachedCashPositionAssignmentStore(CashPositionAssignmentStore inner, int ttl, Clock clock) {
        return new CachedCashPositionAssignmentStore(
                inner,
                Caches.<CashPositionAssignment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<CashPositionAssignment> findCashPositionAssignments(CashPositionAssignmentStore store, CashPositionAssignmentQuery query) {
        return query.apply(store.list());
    }
}
