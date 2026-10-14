package com.acme.finance.regreport.validation.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ValidationMetricStores {
    private ValidationMetricStores() {}

    public static ValidationMetricStore newMemoryValidationMetricStore() {
        return new MemoryValidationMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static ValidationMetricStore newCachedValidationMetricStore(ValidationMetricStore inner, int ttl, Clock clock) {
        return new CachedValidationMetricStore(inner, Caches.<ValidationMetric>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ValidationMetric> findValidationMetrics(ValidationMetricStore store, ValidationMetricQuery query) {
        return query.apply(store.list());
    }
}
