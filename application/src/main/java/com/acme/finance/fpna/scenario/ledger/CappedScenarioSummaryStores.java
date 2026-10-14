package com.acme.finance.fpna.scenario.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedScenarioSummaryStores {
    private CappedScenarioSummaryStores() {}

    public static CappedScenarioSummaryStore newMemoryCappedScenarioSummaryStore() {
        return new MemoryCappedScenarioSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedScenarioSummaryStore newCachedCappedScenarioSummaryStore(CappedScenarioSummaryStore inner, int ttl, Clock clock) {
        return new CachedCappedScenarioSummaryStore(
                inner,
                Caches.<CappedScenarioSummary>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<CappedScenarioSummary> findCappedScenarioSummaries(CappedScenarioSummaryStore store, CappedScenarioSummaryQuery query) {
        return query.apply(store.list());
    }
}
