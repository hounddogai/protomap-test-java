package com.acme.finance.investor.nav.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedNavProposalStores {
    private BatchedNavProposalStores() {}

    public static BatchedNavProposalStore newMemoryBatchedNavProposalStore() {
        return new MemoryBatchedNavProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedNavProposalStore newCachedBatchedNavProposalStore(BatchedNavProposalStore inner, int ttl, Clock clock) {
        return new CachedBatchedNavProposalStore(inner, Caches.<BatchedNavProposal>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<BatchedNavProposal> findBatchedNavProposals(BatchedNavProposalStore store, BatchedNavProposalQuery query) {
        return query.apply(store.list());
    }
}
