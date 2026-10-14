package com.acme.finance.leasing.rightofuse.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUsePlanStores {
    private RightOfUsePlanStores() {}

    public static RightOfUsePlanStore newMemoryRightOfUsePlanStore() {
        return new MemoryRightOfUsePlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUsePlanStore newCachedRightOfUsePlanStore(RightOfUsePlanStore inner, int ttl, Clock clock) {
        return new CachedRightOfUsePlanStore(inner, Caches.<RightOfUsePlan>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<RightOfUsePlan> findRightOfUsePlans(RightOfUsePlanStore store, RightOfUsePlanQuery query) {
        return query.apply(store.list());
    }
}
