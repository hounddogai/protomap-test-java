package com.acme.finance.regreport.validation.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualValidationSlotStores {
    private ManualValidationSlotStores() {}

    public static ManualValidationSlotStore newMemoryManualValidationSlotStore() {
        return new MemoryManualValidationSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualValidationSlotStore newCachedManualValidationSlotStore(ManualValidationSlotStore inner, int ttl, Clock clock) {
        return new CachedManualValidationSlotStore(
                inner,
                Caches.<ManualValidationSlot>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ManualValidationSlot> findManualValidationSlots(ManualValidationSlotStore store, ManualValidationSlotQuery query) {
        return query.apply(store.list());
    }
}
