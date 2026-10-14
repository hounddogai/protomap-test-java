package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachTemplateStores {
    private PolicyBreachTemplateStores() {}

    public static PolicyBreachTemplateStore newMemoryPolicyBreachTemplateStore() {
        return new MemoryPolicyBreachTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachTemplateStore newCachedPolicyBreachTemplateStore(PolicyBreachTemplateStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachTemplateStore(
                inner,
                Caches.<PolicyBreachTemplate>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PolicyBreachTemplate> findPolicyBreachTemplates(PolicyBreachTemplateStore store, PolicyBreachTemplateQuery query) {
        return query.apply(store.list());
    }
}
