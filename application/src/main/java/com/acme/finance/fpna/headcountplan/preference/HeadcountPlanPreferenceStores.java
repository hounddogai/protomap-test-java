package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanPreferenceStores {
    private HeadcountPlanPreferenceStores() {}

    public static HeadcountPlanPreferenceStore newMemoryHeadcountPlanPreferenceStore() {
        return new MemoryHeadcountPlanPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanPreferenceStore newCachedHeadcountPlanPreferenceStore(HeadcountPlanPreferenceStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanPreferenceStore(
                inner,
                Caches.<HeadcountPlanPreference>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<HeadcountPlanPreference> findHeadcountPlanPreferences(HeadcountPlanPreferenceStore store, HeadcountPlanPreferenceQuery query) {
        return query.apply(store.list());
    }
}
