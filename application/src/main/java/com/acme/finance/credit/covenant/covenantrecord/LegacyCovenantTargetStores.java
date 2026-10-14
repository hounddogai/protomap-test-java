package com.acme.finance.credit.covenant.covenantrecord;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyCovenantTargetStores {
    private LegacyCovenantTargetStores() {}

    public static LegacyCovenantTargetStore newMemoryLegacyCovenantTargetStore() {
        return new MemoryLegacyCovenantTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyCovenantTargetStore newCachedLegacyCovenantTargetStore(LegacyCovenantTargetStore inner, int ttl, Clock clock) {
        return new CachedLegacyCovenantTargetStore(
                inner,
                Caches.<LegacyCovenantTarget>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LegacyCovenantTarget> findLegacyCovenantTargets(LegacyCovenantTargetStore store, LegacyCovenantTargetQuery query) {
        return query.apply(store.list());
    }
}
