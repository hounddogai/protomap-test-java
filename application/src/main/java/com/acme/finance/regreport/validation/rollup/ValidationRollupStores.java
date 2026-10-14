package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ValidationRollupStores {
    private ValidationRollupStores() {}

    public static ValidationRollupStore newMemoryValidationRollupStore() {
        return new MemoryValidationRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static ValidationRollupStore newCachedValidationRollupStore(ValidationRollupStore inner, int ttl, Clock clock) {
        return new CachedValidationRollupStore(inner, Caches.<ValidationRollup>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ValidationRollup> findValidationRollups(ValidationRollupStore store, ValidationRollupQuery query) {
        return query.apply(store.list());
    }
}
