package com.acme.finance.regreport.validation.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedValidationThresholdStores {
    private CappedValidationThresholdStores() {}

    public static CappedValidationThresholdStore newMemoryCappedValidationThresholdStore() {
        return new MemoryCappedValidationThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedValidationThresholdStore newCachedCappedValidationThresholdStore(CappedValidationThresholdStore inner, int ttl, Clock clock) {
        return new CachedCappedValidationThresholdStore(
                inner,
                Caches.<CappedValidationThreshold>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<CappedValidationThreshold> findCappedValidationThresholds(CappedValidationThresholdStore store, CappedValidationThresholdQuery query) {
        return query.apply(store.list());
    }
}
