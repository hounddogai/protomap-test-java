package com.acme.finance.regreport.validation.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ValidationPolicyStores {
    private ValidationPolicyStores() {}

    public static ValidationPolicyStore newMemoryValidationPolicyStore() {
        return new MemoryValidationPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static ValidationPolicyStore newCachedValidationPolicyStore(ValidationPolicyStore inner, int ttl, Clock clock) {
        return new CachedValidationPolicyStore(inner, Caches.<ValidationPolicy>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ValidationPolicy> findValidationPolicies(ValidationPolicyStore store, ValidationPolicyQuery query) {
        return query.apply(store.list());
    }
}
