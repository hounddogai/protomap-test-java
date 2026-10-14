package com.acme.finance.investor.distribution.distributionsnapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingDistributionProposalStores {
    private PendingDistributionProposalStores() {}

    public static PendingDistributionProposalStore newMemoryPendingDistributionProposalStore() {
        return new MemoryPendingDistributionProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingDistributionProposalStore newCachedPendingDistributionProposalStore(PendingDistributionProposalStore inner, int ttl, Clock clock) {
        return new CachedPendingDistributionProposalStore(
                inner,
                Caches.<PendingDistributionProposal>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PendingDistributionProposal> findPendingDistributionProposals(PendingDistributionProposalStore store, PendingDistributionProposalQuery query) {
        return query.apply(store.list());
    }
}
