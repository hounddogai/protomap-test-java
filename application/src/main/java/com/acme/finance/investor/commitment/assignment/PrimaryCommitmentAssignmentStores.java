package com.acme.finance.investor.commitment.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryCommitmentAssignmentStores {
    private PrimaryCommitmentAssignmentStores() {}

    public static PrimaryCommitmentAssignmentStore newMemoryPrimaryCommitmentAssignmentStore() {
        return new MemoryPrimaryCommitmentAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryCommitmentAssignmentStore newCachedPrimaryCommitmentAssignmentStore(PrimaryCommitmentAssignmentStore inner, int ttl, Clock clock) {
        return new CachedPrimaryCommitmentAssignmentStore(
                inner,
                Caches.<PrimaryCommitmentAssignment>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryCommitmentAssignment> findPrimaryCommitmentAssignments(PrimaryCommitmentAssignmentStore store, PrimaryCommitmentAssignmentQuery query) {
        return query.apply(store.list());
    }
}
