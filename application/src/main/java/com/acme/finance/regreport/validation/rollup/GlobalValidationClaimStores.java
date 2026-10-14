package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalValidationClaimStores {
    private GlobalValidationClaimStores() {}

    public static GlobalValidationClaimStore newMemoryGlobalValidationClaimStore() {
        return new MemoryGlobalValidationClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalValidationClaimStore newCachedGlobalValidationClaimStore(GlobalValidationClaimStore inner, int ttl, Clock clock) {
        return new CachedGlobalValidationClaimStore(
                inner,
                Caches.<GlobalValidationClaim>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<GlobalValidationClaim> findGlobalValidationClaims(GlobalValidationClaimStore store, GlobalValidationClaimQuery query) {
        return query.apply(store.list());
    }
}
