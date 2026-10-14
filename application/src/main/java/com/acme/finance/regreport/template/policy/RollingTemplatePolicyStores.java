package com.acme.finance.regreport.template.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingTemplatePolicyStores {
    private RollingTemplatePolicyStores() {}

    public static RollingTemplatePolicyStore newMemoryRollingTemplatePolicyStore() {
        return new MemoryRollingTemplatePolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingTemplatePolicyStore newCachedRollingTemplatePolicyStore(RollingTemplatePolicyStore inner, int ttl, Clock clock) {
        return new CachedRollingTemplatePolicyStore(
                inner,
                Caches.<RollingTemplatePolicy>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RollingTemplatePolicy> findRollingTemplatePolicies(RollingTemplatePolicyStore store, RollingTemplatePolicyQuery query) {
        return query.apply(store.list());
    }
}
