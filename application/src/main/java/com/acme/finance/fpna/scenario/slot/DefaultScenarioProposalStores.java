package com.acme.finance.fpna.scenario.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultScenarioProposalStores {
    private DefaultScenarioProposalStores() {}

    public static DefaultScenarioProposalStore newMemoryDefaultScenarioProposalStore() {
        return new MemoryDefaultScenarioProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultScenarioProposalStore newCachedDefaultScenarioProposalStore(DefaultScenarioProposalStore inner, int ttl, Clock clock) {
        return new CachedDefaultScenarioProposalStore(
                inner,
                Caches.<DefaultScenarioProposal>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<DefaultScenarioProposal> findDefaultScenarioProposals(DefaultScenarioProposalStore store, DefaultScenarioProposalQuery query) {
        return query.apply(store.list());
    }
}
