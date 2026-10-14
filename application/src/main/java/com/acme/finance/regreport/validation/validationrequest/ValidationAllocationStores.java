package com.acme.finance.regreport.validation.validationrequest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ValidationAllocationStores {
    private ValidationAllocationStores() {}

    public static ValidationAllocationStore newMemoryValidationAllocationStore() {
        return new MemoryValidationAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static ValidationAllocationStore newCachedValidationAllocationStore(ValidationAllocationStore inner, int ttl, Clock clock) {
        return new CachedValidationAllocationStore(
                inner,
                Caches.<ValidationAllocation>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ValidationAllocation> findValidationAllocations(ValidationAllocationStore store, ValidationAllocationQuery query) {
        return query.apply(store.list());
    }
}
