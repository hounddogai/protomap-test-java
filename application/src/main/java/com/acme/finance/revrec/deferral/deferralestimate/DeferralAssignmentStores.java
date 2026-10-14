package com.acme.finance.revrec.deferral.deferralestimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralAssignmentStores {
    private DeferralAssignmentStores() {}

    public static DeferralAssignmentStore newMemoryDeferralAssignmentStore() {
        return new MemoryDeferralAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralAssignmentStore newCachedDeferralAssignmentStore(DeferralAssignmentStore inner, int ttl, Clock clock) {
        return new CachedDeferralAssignmentStore(inner, Caches.<DeferralAssignment>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<DeferralAssignment> findDeferralAssignments(DeferralAssignmentStore store, DeferralAssignmentQuery query) {
        return query.apply(store.list());
    }
}
