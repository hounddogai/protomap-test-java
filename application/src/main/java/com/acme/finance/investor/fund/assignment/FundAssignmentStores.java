package com.acme.finance.investor.fund.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundAssignmentStores {
    private FundAssignmentStores() {}

    public static FundAssignmentStore newMemoryFundAssignmentStore() {
        return new MemoryFundAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundAssignmentStore newCachedFundAssignmentStore(FundAssignmentStore inner, int ttl, Clock clock) {
        return new CachedFundAssignmentStore(inner, Caches.<FundAssignment>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<FundAssignment> findFundAssignments(FundAssignmentStore store, FundAssignmentQuery query) {
        return query.apply(store.list());
    }
}
