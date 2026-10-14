package com.acme.finance.credit.creditline.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultCreditLineAssignmentStores {
    private DefaultCreditLineAssignmentStores() {}

    public static DefaultCreditLineAssignmentStore newMemoryDefaultCreditLineAssignmentStore() {
        return new MemoryDefaultCreditLineAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultCreditLineAssignmentStore newCachedDefaultCreditLineAssignmentStore(DefaultCreditLineAssignmentStore inner, int ttl, Clock clock) {
        return new CachedDefaultCreditLineAssignmentStore(
                inner,
                Caches.<DefaultCreditLineAssignment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<DefaultCreditLineAssignment> findDefaultCreditLineAssignments(DefaultCreditLineAssignmentStore store, DefaultCreditLineAssignmentQuery query) {
        return query.apply(store.list());
    }
}
