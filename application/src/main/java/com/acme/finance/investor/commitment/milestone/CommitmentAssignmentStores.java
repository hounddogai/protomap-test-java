package com.acme.finance.investor.commitment.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CommitmentAssignmentStores {
    private CommitmentAssignmentStores() {}

    public static CommitmentAssignmentStore newMemoryCommitmentAssignmentStore() {
        return new MemoryCommitmentAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static CommitmentAssignmentStore newCachedCommitmentAssignmentStore(CommitmentAssignmentStore inner, int ttl, Clock clock) {
        return new CachedCommitmentAssignmentStore(
                inner,
                Caches.<CommitmentAssignment>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<CommitmentAssignment> findCommitmentAssignments(CommitmentAssignmentStore store, CommitmentAssignmentQuery query) {
        return query.apply(store.list());
    }
}
