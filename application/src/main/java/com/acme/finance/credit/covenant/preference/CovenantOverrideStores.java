package com.acme.finance.credit.covenant.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantOverrideStores {
    private CovenantOverrideStores() {}

    public static CovenantOverrideStore newMemoryCovenantOverrideStore() {
        return new MemoryCovenantOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantOverrideStore newCachedCovenantOverrideStore(CovenantOverrideStore inner, int ttl, Clock clock) {
        return new CachedCovenantOverrideStore(inner, Caches.<CovenantOverride>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<CovenantOverride> findCovenantOverrides(CovenantOverrideStore store, CovenantOverrideQuery query) {
        return query.apply(store.list());
    }
}
