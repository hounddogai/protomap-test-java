package com.acme.finance.leasing.lease.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseProposalStores {
    private LeaseProposalStores() {}

    public static LeaseProposalStore newMemoryLeaseProposalStore() {
        return new MemoryLeaseProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseProposalStore newCachedLeaseProposalStore(LeaseProposalStore inner, int ttl, Clock clock) {
        return new CachedLeaseProposalStore(inner, Caches.<LeaseProposal>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<LeaseProposal> findLeaseProposals(LeaseProposalStore store, LeaseProposalQuery query) {
        return query.apply(store.list());
    }
}
