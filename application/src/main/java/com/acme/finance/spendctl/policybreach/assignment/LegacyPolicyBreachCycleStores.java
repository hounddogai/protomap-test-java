package com.acme.finance.spendctl.policybreach.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyPolicyBreachCycleStores {
    private LegacyPolicyBreachCycleStores() {}

    public static LegacyPolicyBreachCycleStore newMemoryLegacyPolicyBreachCycleStore() {
        return new MemoryLegacyPolicyBreachCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyPolicyBreachCycleStore newCachedLegacyPolicyBreachCycleStore(LegacyPolicyBreachCycleStore inner, int ttl, Clock clock) {
        return new CachedLegacyPolicyBreachCycleStore(
                inner,
                Caches.<LegacyPolicyBreachCycle>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LegacyPolicyBreachCycle> findLegacyPolicyBreachCycles(LegacyPolicyBreachCycleStore store, LegacyPolicyBreachCycleQuery query) {
        return query.apply(store.list());
    }
}
