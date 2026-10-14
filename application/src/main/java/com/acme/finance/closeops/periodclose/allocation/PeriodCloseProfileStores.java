package com.acme.finance.closeops.periodclose.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseProfileStores {
    private PeriodCloseProfileStores() {}

    public static PeriodCloseProfileStore newMemoryPeriodCloseProfileStore() {
        return new MemoryPeriodCloseProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseProfileStore newCachedPeriodCloseProfileStore(PeriodCloseProfileStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseProfileStore(inner, Caches.<PeriodCloseProfile>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PeriodCloseProfile> findPeriodCloseProfiles(PeriodCloseProfileStore store, PeriodCloseProfileQuery query) {
        return query.apply(store.list());
    }
}
