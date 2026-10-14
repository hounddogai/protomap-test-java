package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualHeadcountPlanPreferenceStores {
    private ManualHeadcountPlanPreferenceStores() {}

    public static ManualHeadcountPlanPreferenceStore newMemoryManualHeadcountPlanPreferenceStore() {
        return new MemoryManualHeadcountPlanPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualHeadcountPlanPreferenceStore newCachedManualHeadcountPlanPreferenceStore(ManualHeadcountPlanPreferenceStore inner, int ttl, Clock clock) {
        return new CachedManualHeadcountPlanPreferenceStore(
                inner,
                Caches.<ManualHeadcountPlanPreference>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ManualHeadcountPlanPreference> findManualHeadcountPlanPreferences(ManualHeadcountPlanPreferenceStore store, ManualHeadcountPlanPreferenceQuery query) {
        return query.apply(store.list());
    }
}
