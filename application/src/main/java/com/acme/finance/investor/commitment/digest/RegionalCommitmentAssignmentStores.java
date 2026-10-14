package com.acme.finance.investor.commitment.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalCommitmentAssignmentStores {
    private RegionalCommitmentAssignmentStores() {}

    public static RegionalCommitmentAssignmentStore newMemoryRegionalCommitmentAssignmentStore() {
        return new MemoryRegionalCommitmentAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalCommitmentAssignmentStore newCachedRegionalCommitmentAssignmentStore(RegionalCommitmentAssignmentStore inner, int ttl, Clock clock) {
        return new CachedRegionalCommitmentAssignmentStore(
                inner,
                Caches.<RegionalCommitmentAssignment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RegionalCommitmentAssignment> findRegionalCommitmentAssignments(RegionalCommitmentAssignmentStore store, RegionalCommitmentAssignmentQuery query) {
        return query.apply(store.list());
    }
}
