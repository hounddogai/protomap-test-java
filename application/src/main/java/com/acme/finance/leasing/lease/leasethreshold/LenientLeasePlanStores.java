package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientLeasePlanStores {
    private LenientLeasePlanStores() {}

    public static LenientLeasePlanStore newMemoryLenientLeasePlanStore() {
        return new MemoryLenientLeasePlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientLeasePlanStore newCachedLenientLeasePlanStore(LenientLeasePlanStore inner, int ttl, Clock clock) {
        return new CachedLenientLeasePlanStore(inner, Caches.<LenientLeasePlan>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<LenientLeasePlan> findLenientLeasePlans(LenientLeasePlanStore store, LenientLeasePlanQuery query) {
        return query.apply(store.list());
    }
}
