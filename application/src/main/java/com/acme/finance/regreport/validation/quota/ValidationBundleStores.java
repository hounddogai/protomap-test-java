package com.acme.finance.regreport.validation.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ValidationBundleStores {
    private ValidationBundleStores() {}

    public static ValidationBundleStore newMemoryValidationBundleStore() {
        return new MemoryValidationBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ValidationBundleStore newCachedValidationBundleStore(ValidationBundleStore inner, int ttl, Clock clock) {
        return new CachedValidationBundleStore(inner, Caches.<ValidationBundle>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ValidationBundle> findValidationBundles(ValidationBundleStore store, ValidationBundleQuery query) {
        return query.apply(store.list());
    }
}
