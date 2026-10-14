package com.acme.finance.closeops.accrual.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictAccrualTargetStores {
    private StrictAccrualTargetStores() {}

    public static StrictAccrualTargetStore newMemoryStrictAccrualTargetStore() {
        return new MemoryStrictAccrualTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictAccrualTargetStore newCachedStrictAccrualTargetStore(StrictAccrualTargetStore inner, int ttl, Clock clock) {
        return new CachedStrictAccrualTargetStore(
                inner,
                Caches.<StrictAccrualTarget>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<StrictAccrualTarget> findStrictAccrualTargets(StrictAccrualTargetStore store, StrictAccrualTargetQuery query) {
        return query.apply(store.list());
    }
}
