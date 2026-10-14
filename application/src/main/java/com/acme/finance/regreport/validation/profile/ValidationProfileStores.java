package com.acme.finance.regreport.validation.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ValidationProfileStores {
    private ValidationProfileStores() {}

    public static ValidationProfileStore newMemoryValidationProfileStore() {
        return new MemoryValidationProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static ValidationProfileStore newCachedValidationProfileStore(ValidationProfileStore inner, int ttl, Clock clock) {
        return new CachedValidationProfileStore(inner, Caches.<ValidationProfile>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ValidationProfile> findValidationProfiles(ValidationProfileStore store, ValidationProfileQuery query) {
        return query.apply(store.list());
    }
}
