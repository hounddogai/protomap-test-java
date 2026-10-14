package com.acme.finance.investor.fund.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundProposalStores {
    private FundProposalStores() {}

    public static FundProposalStore newMemoryFundProposalStore() {
        return new MemoryFundProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundProposalStore newCachedFundProposalStore(FundProposalStore inner, int ttl, Clock clock) {
        return new CachedFundProposalStore(inner, Caches.<FundProposal>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<FundProposal> findFundProposals(FundProposalStore store, FundProposalQuery query) {
        return query.apply(store.list());
    }
}
