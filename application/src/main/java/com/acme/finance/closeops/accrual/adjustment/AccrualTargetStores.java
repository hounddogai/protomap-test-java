package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualTargetStores {
    private AccrualTargetStores() {}

    public static AccrualTargetStore newMemoryAccrualTargetStore() {
        return new MemoryAccrualTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualTargetStore newCachedAccrualTargetStore(AccrualTargetStore inner, int ttl, Clock clock) {
        return new CachedAccrualTargetStore(inner, Caches.<AccrualTarget>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<AccrualTarget> findAccrualTargets(AccrualTargetStore store, AccrualTargetQuery query) {
        return query.apply(store.list());
    }
}
