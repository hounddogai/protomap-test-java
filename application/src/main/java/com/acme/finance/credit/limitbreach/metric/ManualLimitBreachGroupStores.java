package com.acme.finance.credit.limitbreach.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualLimitBreachGroupStores {
    private ManualLimitBreachGroupStores() {}

    public static ManualLimitBreachGroupStore newMemoryManualLimitBreachGroupStore() {
        return new MemoryManualLimitBreachGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualLimitBreachGroupStore newCachedManualLimitBreachGroupStore(ManualLimitBreachGroupStore inner, int ttl, Clock clock) {
        return new CachedManualLimitBreachGroupStore(
                inner,
                Caches.<ManualLimitBreachGroup>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ManualLimitBreachGroup> findManualLimitBreachGroups(ManualLimitBreachGroupStore store, ManualLimitBreachGroupQuery query) {
        return query.apply(store.list());
    }
}
