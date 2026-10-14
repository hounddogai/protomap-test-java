package com.acme.finance.credit.creditline.lineplan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineAssignmentStores {
    private CreditLineAssignmentStores() {}

    public static CreditLineAssignmentStore newMemoryCreditLineAssignmentStore() {
        return new MemoryCreditLineAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineAssignmentStore newCachedCreditLineAssignmentStore(CreditLineAssignmentStore inner, int ttl, Clock clock) {
        return new CachedCreditLineAssignmentStore(
                inner,
                Caches.<CreditLineAssignment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<CreditLineAssignment> findCreditLineAssignments(CreditLineAssignmentStore store, CreditLineAssignmentQuery query) {
        return query.apply(store.list());
    }
}
