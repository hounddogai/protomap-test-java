package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyPolicyBreachWindowStores {
    private LegacyPolicyBreachWindowStores() {}

    public static LegacyPolicyBreachWindowStore newMemoryLegacyPolicyBreachWindowStore() {
        return new MemoryLegacyPolicyBreachWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyPolicyBreachWindowStore newCachedLegacyPolicyBreachWindowStore(LegacyPolicyBreachWindowStore inner, int ttl, Clock clock) {
        return new CachedLegacyPolicyBreachWindowStore(
                inner,
                Caches.<LegacyPolicyBreachWindow>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LegacyPolicyBreachWindow> findLegacyPolicyBreachWindows(LegacyPolicyBreachWindowStore store, LegacyPolicyBreachWindowQuery query) {
        return query.apply(store.list());
    }
}
