package com.acme.finance.leasing.lease.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingLeaseProposalStores {
    private PendingLeaseProposalStores() {}

    public static PendingLeaseProposalStore newMemoryPendingLeaseProposalStore() {
        return new MemoryPendingLeaseProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingLeaseProposalStore newCachedPendingLeaseProposalStore(PendingLeaseProposalStore inner, int ttl, Clock clock) {
        return new CachedPendingLeaseProposalStore(
                inner,
                Caches.<PendingLeaseProposal>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PendingLeaseProposal> findPendingLeaseProposals(PendingLeaseProposalStore store, PendingLeaseProposalQuery query) {
        return query.apply(store.list());
    }
}
