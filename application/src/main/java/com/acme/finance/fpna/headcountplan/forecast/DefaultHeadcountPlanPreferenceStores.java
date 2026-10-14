package com.acme.finance.fpna.headcountplan.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultHeadcountPlanPreferenceStores {
    private DefaultHeadcountPlanPreferenceStores() {}

    public static DefaultHeadcountPlanPreferenceStore newMemoryDefaultHeadcountPlanPreferenceStore() {
        return new MemoryDefaultHeadcountPlanPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultHeadcountPlanPreferenceStore newCachedDefaultHeadcountPlanPreferenceStore(DefaultHeadcountPlanPreferenceStore inner, int ttl, Clock clock) {
        return new CachedDefaultHeadcountPlanPreferenceStore(
                inner,
                Caches.<DefaultHeadcountPlanPreference>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<DefaultHeadcountPlanPreference> findDefaultHeadcountPlanPreferences(DefaultHeadcountPlanPreferenceStore store, DefaultHeadcountPlanPreferenceQuery query) {
        return query.apply(store.list());
    }
}
