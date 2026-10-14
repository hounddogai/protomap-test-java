package com.acme.finance.credit.creditline.lineassignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientCreditLineAssignmentStores {
    private LenientCreditLineAssignmentStores() {}

    public static LenientCreditLineAssignmentStore newMemoryLenientCreditLineAssignmentStore() {
        return new MemoryLenientCreditLineAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientCreditLineAssignmentStore newCachedLenientCreditLineAssignmentStore(LenientCreditLineAssignmentStore inner, int ttl, Clock clock) {
        return new CachedLenientCreditLineAssignmentStore(
                inner,
                Caches.<LenientCreditLineAssignment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LenientCreditLineAssignment> findLenientCreditLineAssignments(LenientCreditLineAssignmentStore store, LenientCreditLineAssignmentQuery query) {
        return query.apply(store.list());
    }
}
