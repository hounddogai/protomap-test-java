package com.acme.finance.regreport.validation.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ValidationEstimateStores {
    private ValidationEstimateStores() {}

    public static ValidationEstimateStore newMemoryValidationEstimateStore() {
        return new MemoryValidationEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static ValidationEstimateStore newCachedValidationEstimateStore(ValidationEstimateStore inner, int ttl, Clock clock) {
        return new CachedValidationEstimateStore(inner, Caches.<ValidationEstimate>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ValidationEstimate> findValidationEstimates(ValidationEstimateStore store, ValidationEstimateQuery query) {
        return query.apply(store.list());
    }
}
