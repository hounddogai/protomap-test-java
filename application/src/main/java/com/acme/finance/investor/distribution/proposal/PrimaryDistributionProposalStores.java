package com.acme.finance.investor.distribution.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryDistributionProposalStores {
    private PrimaryDistributionProposalStores() {}

    public static PrimaryDistributionProposalStore newMemoryPrimaryDistributionProposalStore() {
        return new MemoryPrimaryDistributionProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryDistributionProposalStore newCachedPrimaryDistributionProposalStore(PrimaryDistributionProposalStore inner, int ttl, Clock clock) {
        return new CachedPrimaryDistributionProposalStore(
                inner,
                Caches.<PrimaryDistributionProposal>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryDistributionProposal> findPrimaryDistributionProposals(PrimaryDistributionProposalStore store, PrimaryDistributionProposalQuery query) {
        return query.apply(store.list());
    }
}
