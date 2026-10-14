package com.acme.finance.leasing.remeasurement.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementSlotStores {
    private RemeasurementSlotStores() {}

    public static RemeasurementSlotStore newMemoryRemeasurementSlotStore() {
        return new MemoryRemeasurementSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementSlotStore newCachedRemeasurementSlotStore(RemeasurementSlotStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementSlotStore(inner, Caches.<RemeasurementSlot>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<RemeasurementSlot> findRemeasurementSlots(RemeasurementSlotStore store, RemeasurementSlotQuery query) {
        return query.apply(store.list());
    }
}
