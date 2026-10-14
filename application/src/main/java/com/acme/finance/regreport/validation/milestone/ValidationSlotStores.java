package com.acme.finance.regreport.validation.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ValidationSlotStores {
    private ValidationSlotStores() {}

    public static ValidationSlotStore newMemoryValidationSlotStore() {
        return new MemoryValidationSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static ValidationSlotStore newCachedValidationSlotStore(ValidationSlotStore inner, int ttl, Clock clock) {
        return new CachedValidationSlotStore(inner, Caches.<ValidationSlot>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ValidationSlot> findValidationSlots(ValidationSlotStore store, ValidationSlotQuery query) {
        return query.apply(store.list());
    }
}
