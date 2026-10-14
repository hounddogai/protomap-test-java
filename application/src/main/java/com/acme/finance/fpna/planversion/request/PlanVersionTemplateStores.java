package com.acme.finance.fpna.planversion.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionTemplateStores {
    private PlanVersionTemplateStores() {}

    public static PlanVersionTemplateStore newMemoryPlanVersionTemplateStore() {
        return new MemoryPlanVersionTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionTemplateStore newCachedPlanVersionTemplateStore(PlanVersionTemplateStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionTemplateStore(inner, Caches.<PlanVersionTemplate>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<PlanVersionTemplate> findPlanVersionTemplates(PlanVersionTemplateStore store, PlanVersionTemplateQuery query) {
        return query.apply(store.list());
    }
}
