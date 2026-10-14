package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingScheduleOverrideStores {
    private PendingScheduleOverrideStores() {}

    public static PendingScheduleOverrideStore newMemoryPendingScheduleOverrideStore() {
        return new MemoryPendingScheduleOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingScheduleOverrideStore newCachedPendingScheduleOverrideStore(PendingScheduleOverrideStore inner, int ttl, Clock clock) {
        return new CachedPendingScheduleOverrideStore(
                inner,
                Caches.<PendingScheduleOverride>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PendingScheduleOverride> findPendingScheduleOverrides(PendingScheduleOverrideStore store, PendingScheduleOverrideQuery query) {
        return query.apply(store.list());
    }
}
