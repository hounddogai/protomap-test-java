package com.acme.finance.regreport.template.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplatePlanStores {
    private TemplatePlanStores() {}

    public static TemplatePlanStore newMemoryTemplatePlanStore() {
        return new MemoryTemplatePlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplatePlanStore newCachedTemplatePlanStore(TemplatePlanStore inner, int ttl, Clock clock) {
        return new CachedTemplatePlanStore(inner, Caches.<TemplatePlan>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TemplatePlan> findTemplatePlans(TemplatePlanStore store, TemplatePlanQuery query) {
        return query.apply(store.list());
    }
}
