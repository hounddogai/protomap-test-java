package com.acme.finance.fpna.scenario.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioAgreementStores {
    private ScenarioAgreementStores() {}

    public static ScenarioAgreementStore newMemoryScenarioAgreementStore() {
        return new MemoryScenarioAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioAgreementStore newCachedScenarioAgreementStore(ScenarioAgreementStore inner, int ttl, Clock clock) {
        return new CachedScenarioAgreementStore(inner, Caches.<ScenarioAgreement>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ScenarioAgreement> findScenarioAgreements(ScenarioAgreementStore store, ScenarioAgreementQuery query) {
        return query.apply(store.list());
    }
}
