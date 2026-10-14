package com.acme.finance.fpna.headcountplan.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackHeadcountPlanSlotStores {
    private FallbackHeadcountPlanSlotStores() {}

    public static FallbackHeadcountPlanSlotStore newMemoryFallbackHeadcountPlanSlotStore() {
        return new MemoryFallbackHeadcountPlanSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackHeadcountPlanSlotStore newCachedFallbackHeadcountPlanSlotStore(FallbackHeadcountPlanSlotStore inner, int ttl, Clock clock) {
        return new CachedFallbackHeadcountPlanSlotStore(
                inner,
                Caches.<FallbackHeadcountPlanSlot>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<FallbackHeadcountPlanSlot> findFallbackHeadcountPlanSlots(FallbackHeadcountPlanSlotStore store, FallbackHeadcountPlanSlotQuery query) {
        return query.apply(store.list());
    }
}
