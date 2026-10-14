package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ExposureSlotStores {
    private ExposureSlotStores() {}

    public static ExposureSlotStore newMemoryExposureSlotStore() {
        return new MemoryExposureSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static ExposureSlotStore newCachedExposureSlotStore(ExposureSlotStore inner, int ttl, Clock clock) {
        return new CachedExposureSlotStore(inner, Caches.<ExposureSlot>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ExposureSlot> findExposureSlots(ExposureSlotStore store, ExposureSlotQuery query) {
        return query.apply(store.list());
    }
}
