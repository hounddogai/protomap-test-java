package com.acme.finance.fpna.scenario.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalScenarioProposalStores {
    private RegionalScenarioProposalStores() {}

    public static RegionalScenarioProposalStore newMemoryRegionalScenarioProposalStore() {
        return new MemoryRegionalScenarioProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalScenarioProposalStore newCachedRegionalScenarioProposalStore(RegionalScenarioProposalStore inner, int ttl, Clock clock) {
        return new CachedRegionalScenarioProposalStore(
                inner,
                Caches.<RegionalScenarioProposal>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RegionalScenarioProposal> findRegionalScenarioProposals(RegionalScenarioProposalStore store, RegionalScenarioProposalQuery query) {
        return query.apply(store.list());
    }
}
