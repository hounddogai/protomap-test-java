package com.acme.finance.fpna.scenario.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioProposalStores {
    private ScenarioProposalStores() {}

    public static ScenarioProposalStore newMemoryScenarioProposalStore() {
        return new MemoryScenarioProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioProposalStore newCachedScenarioProposalStore(ScenarioProposalStore inner, int ttl, Clock clock) {
        return new CachedScenarioProposalStore(inner, Caches.<ScenarioProposal>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ScenarioProposal> findScenarioProposals(ScenarioProposalStore store, ScenarioProposalQuery query) {
        return query.apply(store.list());
    }
}
