package com.acme.finance.regreport.template.templatemanifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplatePolicyStores {
    private TemplatePolicyStores() {}

    public static TemplatePolicyStore newMemoryTemplatePolicyStore() {
        return new MemoryTemplatePolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplatePolicyStore newCachedTemplatePolicyStore(TemplatePolicyStore inner, int ttl, Clock clock) {
        return new CachedTemplatePolicyStore(inner, Caches.<TemplatePolicy>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<TemplatePolicy> findTemplatePolicies(TemplatePolicyStore store, TemplatePolicyQuery query) {
        return query.apply(store.list());
    }
}
