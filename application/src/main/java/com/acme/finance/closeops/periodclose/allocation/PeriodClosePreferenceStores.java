package com.acme.finance.closeops.periodclose.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodClosePreferenceStores {
    private PeriodClosePreferenceStores() {}

    public static PeriodClosePreferenceStore newMemoryPeriodClosePreferenceStore() {
        return new MemoryPeriodClosePreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodClosePreferenceStore newCachedPeriodClosePreferenceStore(PeriodClosePreferenceStore inner, int ttl, Clock clock) {
        return new CachedPeriodClosePreferenceStore(
                inner,
                Caches.<PeriodClosePreference>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PeriodClosePreference> findPeriodClosePreferences(PeriodClosePreferenceStore store, PeriodClosePreferenceQuery query) {
        return query.apply(store.list());
    }
}
