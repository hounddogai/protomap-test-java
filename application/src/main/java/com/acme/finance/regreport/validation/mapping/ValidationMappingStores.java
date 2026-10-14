package com.acme.finance.regreport.validation.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ValidationMappingStores {
    private ValidationMappingStores() {}

    public static ValidationMappingStore newMemoryValidationMappingStore() {
        return new MemoryValidationMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static ValidationMappingStore newCachedValidationMappingStore(ValidationMappingStore inner, int ttl, Clock clock) {
        return new CachedValidationMappingStore(inner, Caches.<ValidationMapping>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ValidationMapping> findValidationMappings(ValidationMappingStore store, ValidationMappingQuery query) {
        return query.apply(store.list());
    }
}
