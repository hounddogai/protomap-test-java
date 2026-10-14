package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingCovenantBaselineStores {
    private RollingCovenantBaselineStores() {}

    public static RollingCovenantBaselineStore newMemoryRollingCovenantBaselineStore() {
        return new MemoryRollingCovenantBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingCovenantBaselineStore newCachedRollingCovenantBaselineStore(RollingCovenantBaselineStore inner, int ttl, Clock clock) {
        return new CachedRollingCovenantBaselineStore(
                inner,
                Caches.<RollingCovenantBaseline>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RollingCovenantBaseline> findRollingCovenantBaselines(RollingCovenantBaselineStore store, RollingCovenantBaselineQuery query) {
        return query.apply(store.list());
    }
}
