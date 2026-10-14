package com.acme.finance.fpna.allocation.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingAllocationProposalStores {
    private PendingAllocationProposalStores() {}

    public static PendingAllocationProposalStore newMemoryPendingAllocationProposalStore() {
        return new MemoryPendingAllocationProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingAllocationProposalStore newCachedPendingAllocationProposalStore(PendingAllocationProposalStore inner, int ttl, Clock clock) {
        return new CachedPendingAllocationProposalStore(
                inner,
                Caches.<PendingAllocationProposal>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PendingAllocationProposal> findPendingAllocationProposals(PendingAllocationProposalStore store, PendingAllocationProposalQuery query) {
        return query.apply(store.list());
    }
}
