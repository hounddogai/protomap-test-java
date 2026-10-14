package com.acme.finance.fpna.planversion.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionSlotStores {
    private PlanVersionSlotStores() {}

    public static PlanVersionSlotStore newMemoryPlanVersionSlotStore() {
        return new MemoryPlanVersionSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionSlotStore newCachedPlanVersionSlotStore(PlanVersionSlotStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionSlotStore(inner, Caches.<PlanVersionSlot>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<PlanVersionSlot> findPlanVersionSlots(PlanVersionSlotStore store, PlanVersionSlotQuery query) {
        return query.apply(store.list());
    }
}
