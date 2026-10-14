package com.acme.finance.leasing.renewal.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultRenewalAssignmentStores {
    private DefaultRenewalAssignmentStores() {}

    public static DefaultRenewalAssignmentStore newMemoryDefaultRenewalAssignmentStore() {
        return new MemoryDefaultRenewalAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultRenewalAssignmentStore newCachedDefaultRenewalAssignmentStore(DefaultRenewalAssignmentStore inner, int ttl, Clock clock) {
        return new CachedDefaultRenewalAssignmentStore(
                inner,
                Caches.<DefaultRenewalAssignment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<DefaultRenewalAssignment> findDefaultRenewalAssignments(DefaultRenewalAssignmentStore store, DefaultRenewalAssignmentQuery query) {
        return query.apply(store.list());
    }
}
