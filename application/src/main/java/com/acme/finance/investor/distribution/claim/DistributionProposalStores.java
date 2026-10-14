package com.acme.finance.investor.distribution.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionProposalStores {
    private DistributionProposalStores() {}

    public static DistributionProposalStore newMemoryDistributionProposalStore() {
        return new MemoryDistributionProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionProposalStore newCachedDistributionProposalStore(DistributionProposalStore inner, int ttl, Clock clock) {
        return new CachedDistributionProposalStore(
                inner,
                Caches.<DistributionProposal>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<DistributionProposal> findDistributionProposals(DistributionProposalStore store, DistributionProposalQuery query) {
        return query.apply(store.list());
    }
}
