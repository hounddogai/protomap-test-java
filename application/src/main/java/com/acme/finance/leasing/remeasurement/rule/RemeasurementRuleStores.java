package com.acme.finance.leasing.remeasurement.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementRuleStores {
    private RemeasurementRuleStores() {}

    public static RemeasurementRuleStore newMemoryRemeasurementRuleStore() {
        return new MemoryRemeasurementRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementRuleStore newCachedRemeasurementRuleStore(RemeasurementRuleStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementRuleStore(inner, Caches.<RemeasurementRule>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<RemeasurementRule> findRemeasurementRules(RemeasurementRuleStore store, RemeasurementRuleQuery query) {
        return query.apply(store.list());
    }
}
