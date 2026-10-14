package com.acme.finance.fpna.scenario.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledScenarioSummaryStores {
    private ScheduledScenarioSummaryStores() {}

    public static ScheduledScenarioSummaryStore newMemoryScheduledScenarioSummaryStore() {
        return new MemoryScheduledScenarioSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledScenarioSummaryStore newCachedScheduledScenarioSummaryStore(ScheduledScenarioSummaryStore inner, int ttl, Clock clock) {
        return new CachedScheduledScenarioSummaryStore(
                inner,
                Caches.<ScheduledScenarioSummary>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledScenarioSummary> findScheduledScenarioSummaries(ScheduledScenarioSummaryStore store, ScheduledScenarioSummaryQuery query) {
        return query.apply(store.list());
    }
}
