package com.acme.finance.spendctl.spendlimit.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitProposalStores {
    private SpendLimitProposalStores() {}

    public static SpendLimitProposalStore newMemorySpendLimitProposalStore() {
        return new MemorySpendLimitProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitProposalStore newCachedSpendLimitProposalStore(SpendLimitProposalStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitProposalStore(inner, Caches.<SpendLimitProposal>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<SpendLimitProposal> findSpendLimitProposals(SpendLimitProposalStore store, SpendLimitProposalQuery query) {
        return query.apply(store.list());
    }
}
