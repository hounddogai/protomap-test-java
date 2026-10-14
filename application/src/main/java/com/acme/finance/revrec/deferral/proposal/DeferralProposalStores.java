package com.acme.finance.revrec.deferral.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralProposalStores {
    private DeferralProposalStores() {}

    public static DeferralProposalStore newMemoryDeferralProposalStore() {
        return new MemoryDeferralProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralProposalStore newCachedDeferralProposalStore(DeferralProposalStore inner, int ttl, Clock clock) {
        return new CachedDeferralProposalStore(inner, Caches.<DeferralProposal>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<DeferralProposal> findDeferralProposals(DeferralProposalStore store, DeferralProposalQuery query) {
        return query.apply(store.list());
    }
}
