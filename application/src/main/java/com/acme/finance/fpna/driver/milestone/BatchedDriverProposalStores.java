package com.acme.finance.fpna.driver.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedDriverProposalStores {
    private BatchedDriverProposalStores() {}

    public static BatchedDriverProposalStore newMemoryBatchedDriverProposalStore() {
        return new MemoryBatchedDriverProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedDriverProposalStore newCachedBatchedDriverProposalStore(BatchedDriverProposalStore inner, int ttl, Clock clock) {
        return new CachedBatchedDriverProposalStore(
                inner,
                Caches.<BatchedDriverProposal>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<BatchedDriverProposal> findBatchedDriverProposals(BatchedDriverProposalStore store, BatchedDriverProposalQuery query) {
        return query.apply(store.list());
    }
}
