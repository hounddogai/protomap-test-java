package com.acme.finance.taxops.provision.provisionthreshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionRuleStores {
    private ProvisionRuleStores() {}

    public static ProvisionRuleStore newMemoryProvisionRuleStore() {
        return new MemoryProvisionRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionRuleStore newCachedProvisionRuleStore(ProvisionRuleStore inner, int ttl, Clock clock) {
        return new CachedProvisionRuleStore(inner, Caches.<ProvisionRule>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ProvisionRule> findProvisionRules(ProvisionRuleStore store, ProvisionRuleQuery query) {
        return query.apply(store.list());
    }
}
