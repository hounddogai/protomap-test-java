package com.acme.finance.revrec.schedule.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduleClaimStores {
    private ScheduleClaimStores() {}

    public static ScheduleClaimStore newMemoryScheduleClaimStore() {
        return new MemoryScheduleClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduleClaimStore newCachedScheduleClaimStore(ScheduleClaimStore inner, int ttl, Clock clock) {
        return new CachedScheduleClaimStore(inner, Caches.<ScheduleClaim>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ScheduleClaim> findScheduleClaims(ScheduleClaimStore store, ScheduleClaimQuery query) {
        return query.apply(store.list());
    }
}
