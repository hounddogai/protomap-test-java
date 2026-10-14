package com.acme.finance.fpna.scenario.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioLedgerStores {
    private ScenarioLedgerStores() {}

    public static ScenarioLedgerStore newMemoryScenarioLedgerStore() {
        return new MemoryScenarioLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioLedgerStore newCachedScenarioLedgerStore(ScenarioLedgerStore inner, int ttl, Clock clock) {
        return new CachedScenarioLedgerStore(inner, Caches.<ScenarioLedger>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ScenarioLedger> findScenarioLedgers(ScenarioLedgerStore store, ScenarioLedgerQuery query) {
        return query.apply(store.list());
    }
}
