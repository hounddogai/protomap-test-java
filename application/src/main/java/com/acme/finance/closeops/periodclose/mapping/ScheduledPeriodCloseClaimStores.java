package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledPeriodCloseClaimStores {
    private ScheduledPeriodCloseClaimStores() {}

    public static ScheduledPeriodCloseClaimStore newMemoryScheduledPeriodCloseClaimStore() {
        return new MemoryScheduledPeriodCloseClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledPeriodCloseClaimStore newCachedScheduledPeriodCloseClaimStore(ScheduledPeriodCloseClaimStore inner, int ttl, Clock clock) {
        return new CachedScheduledPeriodCloseClaimStore(
                inner,
                Caches.<ScheduledPeriodCloseClaim>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledPeriodCloseClaim> findScheduledPeriodCloseClaims(ScheduledPeriodCloseClaimStore store, ScheduledPeriodCloseClaimQuery query) {
        return query.apply(store.list());
    }
}
