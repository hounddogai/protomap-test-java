package com.acme.finance.regreport.validation.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ValidationPreferenceStores {
    private ValidationPreferenceStores() {}

    public static ValidationPreferenceStore newMemoryValidationPreferenceStore() {
        return new MemoryValidationPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static ValidationPreferenceStore newCachedValidationPreferenceStore(ValidationPreferenceStore inner, int ttl, Clock clock) {
        return new CachedValidationPreferenceStore(
                inner,
                Caches.<ValidationPreference>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ValidationPreference> findValidationPreferences(ValidationPreferenceStore store, ValidationPreferenceQuery query) {
        return query.apply(store.list());
    }
}
