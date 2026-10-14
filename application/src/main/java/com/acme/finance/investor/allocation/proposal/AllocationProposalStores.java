package com.acme.finance.investor.allocation.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationProposalStores {
    private AllocationProposalStores() {}

    public static AllocationProposalStore newMemoryAllocationProposalStore() {
        return new MemoryAllocationProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationProposalStore newCachedAllocationProposalStore(AllocationProposalStore inner, int ttl, Clock clock) {
        return new CachedAllocationProposalStore(inner, Caches.<AllocationProposal>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<AllocationProposal> findAllocationProposals(AllocationProposalStore store, AllocationProposalQuery query) {
        return query.apply(store.list());
    }
}
