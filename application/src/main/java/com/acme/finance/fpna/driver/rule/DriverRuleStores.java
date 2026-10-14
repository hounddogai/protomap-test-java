package com.acme.finance.fpna.driver.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DriverRuleStores {
    private DriverRuleStores() {}

    public static DriverRuleStore newMemoryDriverRuleStore() {
        return new MemoryDriverRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static DriverRuleStore newCachedDriverRuleStore(DriverRuleStore inner, int ttl, Clock clock) {
        return new CachedDriverRuleStore(inner, Caches.<DriverRule>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<DriverRule> findDriverRules(DriverRuleStore store, DriverRuleQuery query) {
        return query.apply(store.list());
    }
}
