package com.acme.finance.spendctl.spendlimit.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitScheduleStores {
    private SpendLimitScheduleStores() {}

    public static SpendLimitScheduleStore newMemorySpendLimitScheduleStore() {
        return new MemorySpendLimitScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitScheduleStore newCachedSpendLimitScheduleStore(SpendLimitScheduleStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitScheduleStore(inner, Caches.<SpendLimitSchedule>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<SpendLimitSchedule> findSpendLimitSchedules(SpendLimitScheduleStore store, SpendLimitScheduleQuery query) {
        return query.apply(store.list());
    }
}
