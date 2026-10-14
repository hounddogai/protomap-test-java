package com.acme.finance.fpna.headcountplan.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientHeadcountPlanBundleStores {
    private LenientHeadcountPlanBundleStores() {}

    public static LenientHeadcountPlanBundleStore newMemoryLenientHeadcountPlanBundleStore() {
        return new MemoryLenientHeadcountPlanBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientHeadcountPlanBundleStore newCachedLenientHeadcountPlanBundleStore(LenientHeadcountPlanBundleStore inner, int ttl, Clock clock) {
        return new CachedLenientHeadcountPlanBundleStore(
                inner,
                Caches.<LenientHeadcountPlanBundle>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LenientHeadcountPlanBundle> findLenientHeadcountPlanBundles(LenientHeadcountPlanBundleStore store, LenientHeadcountPlanBundleQuery query) {
        return query.apply(store.list());
    }
}
