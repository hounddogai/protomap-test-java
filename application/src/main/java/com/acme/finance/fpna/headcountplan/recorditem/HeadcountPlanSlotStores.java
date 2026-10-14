package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanSlotStores {
    private HeadcountPlanSlotStores() {}

    public static HeadcountPlanSlotStore newMemoryHeadcountPlanSlotStore() {
        return new MemoryHeadcountPlanSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanSlotStore newCachedHeadcountPlanSlotStore(HeadcountPlanSlotStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanSlotStore(inner, Caches.<HeadcountPlanSlot>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<HeadcountPlanSlot> findHeadcountPlanSlots(HeadcountPlanSlotStore store, HeadcountPlanSlotQuery query) {
        return query.apply(store.list());
    }
}
