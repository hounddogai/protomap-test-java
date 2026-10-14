package com.acme.finance.regreport.validation.validationrequest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalValidationRequestStores {
    private GlobalValidationRequestStores() {}

    public static GlobalValidationRequestStore newMemoryGlobalValidationRequestStore() {
        return new MemoryGlobalValidationRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalValidationRequestStore newCachedGlobalValidationRequestStore(GlobalValidationRequestStore inner, int ttl, Clock clock) {
        return new CachedGlobalValidationRequestStore(
                inner,
                Caches.<GlobalValidationRequest>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<GlobalValidationRequest> findGlobalValidationRequests(GlobalValidationRequestStore store, GlobalValidationRequestQuery query) {
        return query.apply(store.list());
    }
}
