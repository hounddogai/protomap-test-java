package com.acme.finance.regreport.validation.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ValidationExceptionStores {
    private ValidationExceptionStores() {}

    public static ValidationExceptionStore newMemoryValidationExceptionStore() {
        return new MemoryValidationExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static ValidationExceptionStore newCachedValidationExceptionStore(ValidationExceptionStore inner, int ttl, Clock clock) {
        return new CachedValidationExceptionStore(
                inner,
                Caches.<ValidationException>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ValidationException> findValidationExceptions(ValidationExceptionStore store, ValidationExceptionQuery query) {
        return query.apply(store.list());
    }
}
