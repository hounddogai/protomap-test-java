package com.acme.finance.spendctl.spendlimit.limitexception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedSpendLimitProposalStores {
    private WeightedSpendLimitProposalStores() {}

    public static WeightedSpendLimitProposalStore newMemoryWeightedSpendLimitProposalStore() {
        return new MemoryWeightedSpendLimitProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedSpendLimitProposalStore newCachedWeightedSpendLimitProposalStore(WeightedSpendLimitProposalStore inner, int ttl, Clock clock) {
        return new CachedWeightedSpendLimitProposalStore(
                inner,
                Caches.<WeightedSpendLimitProposal>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<WeightedSpendLimitProposal> findWeightedSpendLimitProposals(WeightedSpendLimitProposalStore store, WeightedSpendLimitProposalQuery query) {
        return query.apply(store.list());
    }
}
