package com.acme.finance.fpna.planversion.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientPlanVersionAdjustmentStores {
    private LenientPlanVersionAdjustmentStores() {}

    public static LenientPlanVersionAdjustmentStore newMemoryLenientPlanVersionAdjustmentStore() {
        return new MemoryLenientPlanVersionAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientPlanVersionAdjustmentStore newCachedLenientPlanVersionAdjustmentStore(LenientPlanVersionAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedLenientPlanVersionAdjustmentStore(
                inner,
                Caches.<LenientPlanVersionAdjustment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LenientPlanVersionAdjustment> findLenientPlanVersionAdjustments(LenientPlanVersionAdjustmentStore store, LenientPlanVersionAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
