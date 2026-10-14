package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalPlanVersionPreferenceStores {
    private GlobalPlanVersionPreferenceStores() {}

    public static GlobalPlanVersionPreferenceStore newMemoryGlobalPlanVersionPreferenceStore() {
        return new MemoryGlobalPlanVersionPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalPlanVersionPreferenceStore newCachedGlobalPlanVersionPreferenceStore(GlobalPlanVersionPreferenceStore inner, int ttl, Clock clock) {
        return new CachedGlobalPlanVersionPreferenceStore(
                inner,
                Caches.<GlobalPlanVersionPreference>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<GlobalPlanVersionPreference> findGlobalPlanVersionPreferences(GlobalPlanVersionPreferenceStore store, GlobalPlanVersionPreferenceQuery query) {
        return query.apply(store.list());
    }
}
