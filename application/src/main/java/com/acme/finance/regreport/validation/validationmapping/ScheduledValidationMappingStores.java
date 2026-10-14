package com.acme.finance.regreport.validation.validationmapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledValidationMappingStores {
    private ScheduledValidationMappingStores() {}

    public static ScheduledValidationMappingStore newMemoryScheduledValidationMappingStore() {
        return new MemoryScheduledValidationMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledValidationMappingStore newCachedScheduledValidationMappingStore(ScheduledValidationMappingStore inner, int ttl, Clock clock) {
        return new CachedScheduledValidationMappingStore(
                inner,
                Caches.<ScheduledValidationMapping>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledValidationMapping> findScheduledValidationMappings(ScheduledValidationMappingStore store, ScheduledValidationMappingQuery query) {
        return query.apply(store.list());
    }
}
