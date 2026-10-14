package com.acme.finance.credit.creditline.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingCreditLineProposalStores {
    private RollingCreditLineProposalStores() {}

    public static RollingCreditLineProposalStore newMemoryRollingCreditLineProposalStore() {
        return new MemoryRollingCreditLineProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingCreditLineProposalStore newCachedRollingCreditLineProposalStore(RollingCreditLineProposalStore inner, int ttl, Clock clock) {
        return new CachedRollingCreditLineProposalStore(
                inner,
                Caches.<RollingCreditLineProposal>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RollingCreditLineProposal> findRollingCreditLineProposals(RollingCreditLineProposalStore store, RollingCreditLineProposalQuery query) {
        return query.apply(store.list());
    }
}
