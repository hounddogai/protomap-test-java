package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnAssignmentStores {
    private TaxReturnAssignmentStores() {}

    public static TaxReturnAssignmentStore newMemoryTaxReturnAssignmentStore() {
        return new MemoryTaxReturnAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnAssignmentStore newCachedTaxReturnAssignmentStore(TaxReturnAssignmentStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnAssignmentStore(
                inner,
                Caches.<TaxReturnAssignment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<TaxReturnAssignment> findTaxReturnAssignments(TaxReturnAssignmentStore store, TaxReturnAssignmentQuery query) {
        return query.apply(store.list());
    }
}
