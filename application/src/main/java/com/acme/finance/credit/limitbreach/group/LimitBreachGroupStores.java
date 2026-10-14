package com.acme.finance.credit.limitbreach.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachGroupStores {
    private LimitBreachGroupStores() {}

    public static LimitBreachGroupStore newMemoryLimitBreachGroupStore() {
        return new MemoryLimitBreachGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachGroupStore newCachedLimitBreachGroupStore(LimitBreachGroupStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachGroupStore(inner, Caches.<LimitBreachGroup>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<LimitBreachGroup> findLimitBreachGroups(LimitBreachGroupStore store, LimitBreachGroupQuery query) {
        return query.apply(store.list());
    }
}
