package com.acme.finance.leasing.renewal.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedRenewalProposalStores {
    private BatchedRenewalProposalStores() {}

    public static BatchedRenewalProposalStore newMemoryBatchedRenewalProposalStore() {
        return new MemoryBatchedRenewalProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedRenewalProposalStore newCachedBatchedRenewalProposalStore(BatchedRenewalProposalStore inner, int ttl, Clock clock) {
        return new CachedBatchedRenewalProposalStore(
                inner,
                Caches.<BatchedRenewalProposal>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<BatchedRenewalProposal> findBatchedRenewalProposals(BatchedRenewalProposalStore store, BatchedRenewalProposalQuery query) {
        return query.apply(store.list());
    }
}
