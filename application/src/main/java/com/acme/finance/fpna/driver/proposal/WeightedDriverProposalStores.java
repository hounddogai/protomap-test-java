package com.acme.finance.fpna.driver.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedDriverProposalStores {
    private WeightedDriverProposalStores() {}

    public static WeightedDriverProposalStore newMemoryWeightedDriverProposalStore() {
        return new MemoryWeightedDriverProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedDriverProposalStore newCachedWeightedDriverProposalStore(WeightedDriverProposalStore inner, int ttl, Clock clock) {
        return new CachedWeightedDriverProposalStore(
                inner,
                Caches.<WeightedDriverProposal>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<WeightedDriverProposal> findWeightedDriverProposals(WeightedDriverProposalStore store, WeightedDriverProposalQuery query) {
        return query.apply(store.list());
    }
}
