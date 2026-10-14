package com.acme.finance.regreport.validation.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ValidationRequestStores {
    private ValidationRequestStores() {}

    public static ValidationRequestStore newMemoryValidationRequestStore() {
        return new MemoryValidationRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static ValidationRequestStore newCachedValidationRequestStore(ValidationRequestStore inner, int ttl, Clock clock) {
        return new CachedValidationRequestStore(inner, Caches.<ValidationRequest>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ValidationRequest> findValidationRequests(ValidationRequestStore store, ValidationRequestQuery query) {
        return query.apply(store.list());
    }
}
