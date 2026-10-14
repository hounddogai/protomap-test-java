package com.acme.finance.investor.fund.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingFundAssignmentStores {
    private PendingFundAssignmentStores() {}

    public static PendingFundAssignmentStore newMemoryPendingFundAssignmentStore() {
        return new MemoryPendingFundAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingFundAssignmentStore newCachedPendingFundAssignmentStore(PendingFundAssignmentStore inner, int ttl, Clock clock) {
        return new CachedPendingFundAssignmentStore(
                inner,
                Caches.<PendingFundAssignment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PendingFundAssignment> findPendingFundAssignments(PendingFundAssignmentStore store, PendingFundAssignmentQuery query) {
        return query.apply(store.list());
    }
}
