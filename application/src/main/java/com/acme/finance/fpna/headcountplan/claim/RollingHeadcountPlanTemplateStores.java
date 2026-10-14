package com.acme.finance.fpna.headcountplan.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingHeadcountPlanTemplateStores {
    private RollingHeadcountPlanTemplateStores() {}

    public static RollingHeadcountPlanTemplateStore newMemoryRollingHeadcountPlanTemplateStore() {
        return new MemoryRollingHeadcountPlanTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingHeadcountPlanTemplateStore newCachedRollingHeadcountPlanTemplateStore(RollingHeadcountPlanTemplateStore inner, int ttl, Clock clock) {
        return new CachedRollingHeadcountPlanTemplateStore(
                inner,
                Caches.<RollingHeadcountPlanTemplate>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RollingHeadcountPlanTemplate> findRollingHeadcountPlanTemplates(RollingHeadcountPlanTemplateStore store, RollingHeadcountPlanTemplateQuery query) {
        return query.apply(store.list());
    }
}
