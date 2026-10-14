package com.acme.finance.investor.fund.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryFundProposalStores {
    private PrimaryFundProposalStores() {}

    public static PrimaryFundProposalStore newMemoryPrimaryFundProposalStore() {
        return new MemoryPrimaryFundProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryFundProposalStore newCachedPrimaryFundProposalStore(PrimaryFundProposalStore inner, int ttl, Clock clock) {
        return new CachedPrimaryFundProposalStore(
                inner,
                Caches.<PrimaryFundProposal>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryFundProposal> findPrimaryFundProposals(PrimaryFundProposalStore store, PrimaryFundProposalQuery query) {
        return query.apply(store.list());
    }
}
