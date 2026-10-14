package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictPolicyBreachWindowStores {
    private StrictPolicyBreachWindowStores() {}

    public static StrictPolicyBreachWindowStore newMemoryStrictPolicyBreachWindowStore() {
        return new MemoryStrictPolicyBreachWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictPolicyBreachWindowStore newCachedStrictPolicyBreachWindowStore(StrictPolicyBreachWindowStore inner, int ttl, Clock clock) {
        return new CachedStrictPolicyBreachWindowStore(
                inner,
                Caches.<StrictPolicyBreachWindow>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StrictPolicyBreachWindow> findStrictPolicyBreachWindows(StrictPolicyBreachWindowStore store, StrictPolicyBreachWindowQuery query) {
        return query.apply(store.list());
    }
}
