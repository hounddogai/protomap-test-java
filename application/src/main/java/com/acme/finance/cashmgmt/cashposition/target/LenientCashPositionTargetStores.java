package com.acme.finance.cashmgmt.cashposition.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientCashPositionTargetStores {
    private LenientCashPositionTargetStores() {}

    public static LenientCashPositionTargetStore newMemoryLenientCashPositionTargetStore() {
        return new MemoryLenientCashPositionTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientCashPositionTargetStore newCachedLenientCashPositionTargetStore(LenientCashPositionTargetStore inner, int ttl, Clock clock) {
        return new CachedLenientCashPositionTargetStore(
                inner,
                Caches.<LenientCashPositionTarget>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LenientCashPositionTarget> findLenientCashPositionTargets(LenientCashPositionTargetStore store, LenientCashPositionTargetQuery query) {
        return query.apply(store.list());
    }
}
