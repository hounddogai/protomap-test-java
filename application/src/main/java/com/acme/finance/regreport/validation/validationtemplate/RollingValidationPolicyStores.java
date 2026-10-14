package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingValidationPolicyStores {
    private RollingValidationPolicyStores() {}

    public static RollingValidationPolicyStore newMemoryRollingValidationPolicyStore() {
        return new MemoryRollingValidationPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingValidationPolicyStore newCachedRollingValidationPolicyStore(RollingValidationPolicyStore inner, int ttl, Clock clock) {
        return new CachedRollingValidationPolicyStore(
                inner,
                Caches.<RollingValidationPolicy>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RollingValidationPolicy> findRollingValidationPolicies(RollingValidationPolicyStore store, RollingValidationPolicyQuery query) {
        return query.apply(store.list());
    }
}
