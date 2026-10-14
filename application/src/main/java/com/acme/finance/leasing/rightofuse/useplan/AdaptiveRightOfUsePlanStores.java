package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveRightOfUsePlanStores {
    private AdaptiveRightOfUsePlanStores() {}

    public static AdaptiveRightOfUsePlanStore newMemoryAdaptiveRightOfUsePlanStore() {
        return new MemoryAdaptiveRightOfUsePlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveRightOfUsePlanStore newCachedAdaptiveRightOfUsePlanStore(AdaptiveRightOfUsePlanStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveRightOfUsePlanStore(
                inner,
                Caches.<AdaptiveRightOfUsePlan>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveRightOfUsePlan> findAdaptiveRightOfUsePlans(AdaptiveRightOfUsePlanStore store, AdaptiveRightOfUsePlanQuery query) {
        return query.apply(store.list());
    }
}
