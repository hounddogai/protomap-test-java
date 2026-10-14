package com.acme.finance.leasing.rightofuse.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedRightOfUsePlanStores {
    private CappedRightOfUsePlanStores() {}

    public static CappedRightOfUsePlanStore newMemoryCappedRightOfUsePlanStore() {
        return new MemoryCappedRightOfUsePlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedRightOfUsePlanStore newCachedCappedRightOfUsePlanStore(CappedRightOfUsePlanStore inner, int ttl, Clock clock) {
        return new CachedCappedRightOfUsePlanStore(
                inner,
                Caches.<CappedRightOfUsePlan>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<CappedRightOfUsePlan> findCappedRightOfUsePlans(CappedRightOfUsePlanStore store, CappedRightOfUsePlanQuery query) {
        return query.apply(store.list());
    }
}
