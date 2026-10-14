package com.acme.finance.regreport.validation.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ValidationVarianceStores {
    private ValidationVarianceStores() {}

    public static ValidationVarianceStore newMemoryValidationVarianceStore() {
        return new MemoryValidationVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static ValidationVarianceStore newCachedValidationVarianceStore(ValidationVarianceStore inner, int ttl, Clock clock) {
        return new CachedValidationVarianceStore(inner, Caches.<ValidationVariance>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ValidationVariance> findValidationVariances(ValidationVarianceStore store, ValidationVarianceQuery query) {
        return query.apply(store.list());
    }
}
