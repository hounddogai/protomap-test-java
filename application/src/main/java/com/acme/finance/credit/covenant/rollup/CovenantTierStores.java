package com.acme.finance.credit.covenant.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantTierStores {
    private CovenantTierStores() {}

    public static CovenantTierStore newMemoryCovenantTierStore() {
        return new MemoryCovenantTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantTierStore newCachedCovenantTierStore(CovenantTierStore inner, int ttl, Clock clock) {
        return new CachedCovenantTierStore(inner, Caches.<CovenantTier>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CovenantTier> findCovenantTiers(CovenantTierStore store, CovenantTierQuery query) {
        return query.apply(store.list());
    }
}
