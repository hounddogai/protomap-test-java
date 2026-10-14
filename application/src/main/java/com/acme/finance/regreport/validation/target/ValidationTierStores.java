package com.acme.finance.regreport.validation.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ValidationTierStores {
    private ValidationTierStores() {}

    public static ValidationTierStore newMemoryValidationTierStore() {
        return new MemoryValidationTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static ValidationTierStore newCachedValidationTierStore(ValidationTierStore inner, int ttl, Clock clock) {
        return new CachedValidationTierStore(inner, Caches.<ValidationTier>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ValidationTier> findValidationTiers(ValidationTierStore store, ValidationTierQuery query) {
        return query.apply(store.list());
    }
}
