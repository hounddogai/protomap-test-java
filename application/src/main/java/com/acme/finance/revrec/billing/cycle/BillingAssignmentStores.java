package com.acme.finance.revrec.billing.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingAssignmentStores {
    private BillingAssignmentStores() {}

    public static BillingAssignmentStore newMemoryBillingAssignmentStore() {
        return new MemoryBillingAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingAssignmentStore newCachedBillingAssignmentStore(BillingAssignmentStore inner, int ttl, Clock clock) {
        return new CachedBillingAssignmentStore(inner, Caches.<BillingAssignment>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<BillingAssignment> findBillingAssignments(BillingAssignmentStore store, BillingAssignmentQuery query) {
        return query.apply(store.list());
    }
}
