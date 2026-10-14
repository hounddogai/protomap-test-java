package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedDistributionProposalStores {
    private CappedDistributionProposalStores() {}

    public static CappedDistributionProposalStore newMemoryCappedDistributionProposalStore() {
        return new MemoryCappedDistributionProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedDistributionProposalStore newCachedCappedDistributionProposalStore(CappedDistributionProposalStore inner, int ttl, Clock clock) {
        return new CachedCappedDistributionProposalStore(
                inner,
                Caches.<CappedDistributionProposal>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<CappedDistributionProposal> findCappedDistributionProposals(CappedDistributionProposalStore store, CappedDistributionProposalQuery query) {
        return query.apply(store.list());
    }
}
