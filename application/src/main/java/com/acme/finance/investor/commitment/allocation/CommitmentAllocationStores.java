package com.acme.finance.investor.commitment.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CommitmentAllocationStores {
    private CommitmentAllocationStores() {}

    public static CommitmentAllocationStore newMemoryCommitmentAllocationStore() {
        return new MemoryCommitmentAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static CommitmentAllocationStore newCachedCommitmentAllocationStore(CommitmentAllocationStore inner, int ttl, Clock clock) {
        return new CachedCommitmentAllocationStore(
                inner,
                Caches.<CommitmentAllocation>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<CommitmentAllocation> findCommitmentAllocations(CommitmentAllocationStore store, CommitmentAllocationQuery query) {
        return query.apply(store.list());
    }
}
