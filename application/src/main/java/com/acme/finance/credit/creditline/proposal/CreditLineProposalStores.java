package com.acme.finance.credit.creditline.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineProposalStores {
    private CreditLineProposalStores() {}

    public static CreditLineProposalStore newMemoryCreditLineProposalStore() {
        return new MemoryCreditLineProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineProposalStore newCachedCreditLineProposalStore(CreditLineProposalStore inner, int ttl, Clock clock) {
        return new CachedCreditLineProposalStore(inner, Caches.<CreditLineProposal>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CreditLineProposal> findCreditLineProposals(CreditLineProposalStore store, CreditLineProposalQuery query) {
        return query.apply(store.list());
    }
}
