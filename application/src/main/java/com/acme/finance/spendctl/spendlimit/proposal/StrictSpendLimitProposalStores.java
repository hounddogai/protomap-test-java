package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictSpendLimitProposalStores {
    private StrictSpendLimitProposalStores() {}

    public static StrictSpendLimitProposalStore newMemoryStrictSpendLimitProposalStore() {
        return new MemoryStrictSpendLimitProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictSpendLimitProposalStore newCachedStrictSpendLimitProposalStore(StrictSpendLimitProposalStore inner, int ttl, Clock clock) {
        return new CachedStrictSpendLimitProposalStore(
                inner,
                Caches.<StrictSpendLimitProposal>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StrictSpendLimitProposal> findStrictSpendLimitProposals(StrictSpendLimitProposalStore store, StrictSpendLimitProposalQuery query) {
        return query.apply(store.list());
    }
}
